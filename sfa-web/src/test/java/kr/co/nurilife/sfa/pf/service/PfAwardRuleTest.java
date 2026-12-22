package kr.co.nurilife.sfa.pf.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.AmtUtil;

import org.junit.Test;

/** 시상 : 검증, 산식, 연계파일, 상태 전이 */
public class PfAwardRuleTest {

	private static PfAwardVO sample() {
		PfAwardVO vo = new PfAwardVO();
		vo.setAwardNo("PA000002024001");
		vo.setAwardNm("시상명 1");
		vo.setAgentCd("AG009536");
		vo.setAgentNm("최지우");
		vo.setPromoNo("CP000002024001");
		vo.setAwardDt("20231014");
		vo.setAwardTypeCd("01");
		vo.setAwardAmt("300000");
		vo.setTaxAmt("100000");
		vo.setReceiveYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), PfAwardValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		PfAwardVO vo = sample();
		vo.setAwardNo("");
		assertEquals(1, PfAwardValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		PfAwardVO vo = sample();
		vo.setAwardDt("20230230");
		assertFalse(PfAwardValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_taxAmt_awardAmt() {
		PfAwardVO vo = sample();
		vo.setTaxAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getAwardAmt()).add(BigDecimal.ONE)));
		assertFalse(PfAwardValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		PfAwardIfRecord record = new PfAwardIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<PfAwardVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(PfAwardIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getAwardNo(), list.get(0).getAwardNo());
		assertEquals(sample().getAwardNm(), list.get(0).getAwardNm());
		assertEquals(sample().getAgentCd(), list.get(0).getAgentCd());
		assertEquals(sample().getAgentNm(), list.get(0).getAgentNm());
		assertEquals(sample().getPromoNo(), list.get(0).getPromoNo());
		assertEquals(sample().getAwardDt(), list.get(0).getAwardDt());
		assertEquals(sample().getAwardTypeCd(), list.get(0).getAwardTypeCd());
		assertEquals(sample().getAwardAmt(), list.get(0).getAwardAmt());
		assertEquals(sample().getTaxAmt(), list.get(0).getTaxAmt());
		assertEquals(sample().getReceiveYn(), list.get(0).getReceiveYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new PfAwardIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new PfAwardIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (PfAwardIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = PfAwardFlow.INIT;
		state = PfAwardFlow.RULE.next("assign", state);
		state = PfAwardFlow.RULE.next("start", state);
		state = PfAwardFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		PfAwardFlow.RULE.next("complete", PfAwardFlow.INIT);
	}
}
