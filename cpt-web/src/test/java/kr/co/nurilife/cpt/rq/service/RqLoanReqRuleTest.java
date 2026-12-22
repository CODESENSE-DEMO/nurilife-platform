package kr.co.nurilife.cpt.rq.service;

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
import kr.co.nurilife.common.util.DtUtil;

import org.junit.Test;

/** 보험계약대출신청 : 검증, 산식, 연계파일, 상태 전이 */
public class RqLoanReqRuleTest {

	private static RqLoanReqVO sample() {
		RqLoanReqVO vo = new RqLoanReqVO();
		vo.setLoanReqNo("RLR00002024001");
		vo.setContNo("CO00001426");
		vo.setMemberNm("최지우");
		vo.setReqDt("20230307");
		vo.setLimitAmt("1000000");
		vo.setReqAmt("100000");
		vo.setIntRate("3");
		vo.setBankCd("788");
		vo.setAcctNo("AC00001044");
		vo.setExpectPayDt("20230313");
		vo.setRevolvingYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), RqLoanReqValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		RqLoanReqVO vo = sample();
		vo.setLoanReqNo("");
		assertEquals(1, RqLoanReqValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		RqLoanReqVO vo = sample();
		vo.setReqDt("20230230");
		assertFalse(RqLoanReqValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_reqAmt_limitAmt() {
		RqLoanReqVO vo = sample();
		vo.setReqAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getLimitAmt()).add(BigDecimal.ONE)));
		assertFalse(RqLoanReqValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_reqDt_expectPayDt() {
		RqLoanReqVO vo = sample();
		vo.setReqDt(DtUtil.addDays(vo.getExpectPayDt(), 1));
		assertFalse(RqLoanReqValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		RqLoanReqIfRecord record = new RqLoanReqIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<RqLoanReqVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(RqLoanReqIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getLoanReqNo(), list.get(0).getLoanReqNo());
		assertEquals(sample().getContNo(), list.get(0).getContNo());
		assertEquals(sample().getMemberNm(), list.get(0).getMemberNm());
		assertEquals(sample().getReqDt(), list.get(0).getReqDt());
		assertEquals(sample().getLimitAmt(), list.get(0).getLimitAmt());
		assertEquals(sample().getReqAmt(), list.get(0).getReqAmt());
		assertEquals(sample().getIntRate(), list.get(0).getIntRate());
		assertEquals(sample().getBankCd(), list.get(0).getBankCd());
		assertEquals(sample().getAcctNo(), list.get(0).getAcctNo());
		assertEquals(sample().getExpectPayDt(), list.get(0).getExpectPayDt());
		assertEquals(sample().getRevolvingYn(), list.get(0).getRevolvingYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new RqLoanReqIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new RqLoanReqIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (RqLoanReqIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = RqLoanReqFlow.INIT;
		state = RqLoanReqFlow.RULE.next("verify", state);
		state = RqLoanReqFlow.RULE.next("receive", state);
		state = RqLoanReqFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		RqLoanReqFlow.RULE.next("complete", RqLoanReqFlow.INIT);
	}
}
