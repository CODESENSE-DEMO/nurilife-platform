package kr.co.nurilife.fis.rs.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.AmtUtil;

import org.junit.Test;

/** 이연신계약비 : 검증, 산식, 연계파일, 상태 전이 */
public class RsDacRuleTest {

	private static RsDacVO sample() {
		RsDacVO vo = new RsDacVO();
		vo.setDacNo("RD000002024001");
		vo.setContYm("202301");
		vo.setProdCd("PR431");
		vo.setDeferAmt("2500000");
		vo.setAmortAmt("100000");
		vo.setRemainAmt("2400000");
		vo.setAmortMm("3");
		vo.setStartDt("20230126");
		vo.setLapseYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), RsDacValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		RsDacVO vo = sample();
		vo.setDacNo("");
		assertEquals(1, RsDacValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		RsDacVO vo = sample();
		vo.setStartDt("20230230");
		assertFalse(RsDacValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_remainAmt_deferAmt() {
		RsDacVO vo = sample();
		vo.setRemainAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getDeferAmt()).subtract(AmtUtil.toDec(vo.getAmortAmt())).add(BigDecimal.ONE)));
		assertFalse(RsDacValidator.validate(vo).isEmpty());
	}

	@Test
	public void 산식계산_remainAmt() {
		RsDacVO vo = sample();
		vo.setRemainAmt("0");
		RsDacValidator.calculate(vo);
		assertEquals("2400000", vo.getRemainAmt());
		assertTrue(RsDacValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_amortAmt_deferAmt() {
		RsDacVO vo = sample();
		vo.setAmortAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getDeferAmt()).add(BigDecimal.ONE)));
		assertFalse(RsDacValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		RsDacIfRecord record = new RsDacIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<RsDacVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(RsDacIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getDacNo(), list.get(0).getDacNo());
		assertEquals(sample().getContYm(), list.get(0).getContYm());
		assertEquals(sample().getProdCd(), list.get(0).getProdCd());
		assertEquals(sample().getDeferAmt(), list.get(0).getDeferAmt());
		assertEquals(sample().getAmortAmt(), list.get(0).getAmortAmt());
		assertEquals(sample().getRemainAmt(), list.get(0).getRemainAmt());
		assertEquals(sample().getAmortMm(), list.get(0).getAmortMm());
		assertEquals(sample().getStartDt(), list.get(0).getStartDt());
		assertEquals(sample().getLapseYn(), list.get(0).getLapseYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new RsDacIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new RsDacIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (RsDacIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = RsDacFlow.INIT;
		state = RsDacFlow.RULE.next("requestAprv", state);
		state = RsDacFlow.RULE.next("approve", state);
		state = RsDacFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		RsDacFlow.RULE.next("post", RsDacFlow.INIT);
	}
}
