package kr.co.nurilife.fis.rs.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 미보고발생손해액 : 검증, 산식, 연계파일, 상태 전이 */
public class RsIbnrRuleTest {

	private static RsIbnrVO sample() {
		RsIbnrVO vo = new RsIbnrVO();
		vo.setIbnrNo("RI000002024001");
		vo.setBaseDt("20230417");
		vo.setCoverTypeCd("01");
		vo.setAccidentYy("2023");
		vo.setPaidAmt("500000");
		vo.setCaseReserveAmt("500000");
		vo.setIbnrAmt("1000000");
		vo.setDevFactor("22.6");
		vo.setMethodCd("03");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), RsIbnrValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		RsIbnrVO vo = sample();
		vo.setIbnrNo("");
		assertEquals(1, RsIbnrValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		RsIbnrVO vo = sample();
		vo.setBaseDt("20230230");
		assertFalse(RsIbnrValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		RsIbnrIfRecord record = new RsIbnrIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<RsIbnrVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(RsIbnrIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getIbnrNo(), list.get(0).getIbnrNo());
		assertEquals(sample().getBaseDt(), list.get(0).getBaseDt());
		assertEquals(sample().getCoverTypeCd(), list.get(0).getCoverTypeCd());
		assertEquals(sample().getAccidentYy(), list.get(0).getAccidentYy());
		assertEquals(sample().getPaidAmt(), list.get(0).getPaidAmt());
		assertEquals(sample().getCaseReserveAmt(), list.get(0).getCaseReserveAmt());
		assertEquals(sample().getIbnrAmt(), list.get(0).getIbnrAmt());
		assertEquals(sample().getDevFactor(), list.get(0).getDevFactor());
		assertEquals(sample().getMethodCd(), list.get(0).getMethodCd());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new RsIbnrIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new RsIbnrIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (RsIbnrIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = RsIbnrFlow.INIT;
		state = RsIbnrFlow.RULE.next("requestAprv", state);
		state = RsIbnrFlow.RULE.next("approve", state);
		state = RsIbnrFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		RsIbnrFlow.RULE.next("post", RsIbnrFlow.INIT);
	}
}
