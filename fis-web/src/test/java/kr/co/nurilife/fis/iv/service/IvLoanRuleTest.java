package kr.co.nurilife.fis.iv.service;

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

/** 대출자산 : 검증, 산식, 연계파일, 상태 전이 */
public class IvLoanRuleTest {

	private static IvLoanVO sample() {
		IvLoanVO vo = new IvLoanVO();
		vo.setLoanNo("IL000002024001");
		vo.setBorrowerNm("박도윤");
		vo.setLoanTypeCd("01");
		vo.setExecDt("20240601");
		vo.setExpireDt("20240617");
		vo.setLoanAmt("500000");
		vo.setBalanceAmt("250000");
		vo.setIntRate("9.4");
		vo.setCollateralAmt("500000");
		vo.setOverdueDays("8");
		vo.setRefixYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), IvLoanValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		IvLoanVO vo = sample();
		vo.setLoanNo("");
		assertEquals(1, IvLoanValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		IvLoanVO vo = sample();
		vo.setExecDt("20230230");
		assertFalse(IvLoanValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_balanceAmt_loanAmt() {
		IvLoanVO vo = sample();
		vo.setBalanceAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getLoanAmt()).add(BigDecimal.ONE)));
		assertFalse(IvLoanValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_execDt_expireDt() {
		IvLoanVO vo = sample();
		vo.setExecDt(DtUtil.addDays(vo.getExpireDt(), 1));
		assertFalse(IvLoanValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		IvLoanIfRecord record = new IvLoanIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<IvLoanVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(IvLoanIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getLoanNo(), list.get(0).getLoanNo());
		assertEquals(sample().getBorrowerNm(), list.get(0).getBorrowerNm());
		assertEquals(sample().getLoanTypeCd(), list.get(0).getLoanTypeCd());
		assertEquals(sample().getExecDt(), list.get(0).getExecDt());
		assertEquals(sample().getExpireDt(), list.get(0).getExpireDt());
		assertEquals(sample().getLoanAmt(), list.get(0).getLoanAmt());
		assertEquals(sample().getBalanceAmt(), list.get(0).getBalanceAmt());
		assertEquals(sample().getIntRate(), list.get(0).getIntRate());
		assertEquals(sample().getCollateralAmt(), list.get(0).getCollateralAmt());
		assertEquals(sample().getOverdueDays(), list.get(0).getOverdueDays());
		assertEquals(sample().getRefixYn(), list.get(0).getRefixYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new IvLoanIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new IvLoanIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (IvLoanIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = IvLoanFlow.INIT;
		state = IvLoanFlow.RULE.next("requestAprv", state);
		state = IvLoanFlow.RULE.next("approve", state);
		state = IvLoanFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		IvLoanFlow.RULE.next("post", IvLoanFlow.INIT);
	}
}
