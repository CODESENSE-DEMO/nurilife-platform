package kr.co.nurilife.cpt.py.service;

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

/** 환급금지급 : 검증, 산식, 연계파일, 상태 전이 */
public class PyRefundRuleTest {

	private static PyRefundVO sample() {
		PyRefundVO vo = new PyRefundVO();
		vo.setRefundNo("PR000002024001");
		vo.setContNo("CO00007136");
		vo.setMemberNm("김민준");
		vo.setRefundTypeCd("04");
		vo.setOccurDt("20240506");
		vo.setPayDt("20240518");
		vo.setRefundAmt("100000");
		vo.setInterestAmt("300000");
		vo.setTaxAmt("200000");
		vo.setBankCd("022");
		vo.setAcctNo("AC00005141");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), PyRefundValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		PyRefundVO vo = sample();
		vo.setRefundNo("");
		assertEquals(1, PyRefundValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		PyRefundVO vo = sample();
		vo.setOccurDt("20230230");
		assertFalse(PyRefundValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_taxAmt_refundAmt() {
		PyRefundVO vo = sample();
		vo.setTaxAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getRefundAmt()).add(AmtUtil.toDec(vo.getInterestAmt())).add(BigDecimal.ONE)));
		assertFalse(PyRefundValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_occurDt_payDt() {
		PyRefundVO vo = sample();
		vo.setOccurDt(DtUtil.addDays(vo.getPayDt(), 1));
		assertFalse(PyRefundValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		PyRefundIfRecord record = new PyRefundIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<PyRefundVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(PyRefundIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getRefundNo(), list.get(0).getRefundNo());
		assertEquals(sample().getContNo(), list.get(0).getContNo());
		assertEquals(sample().getMemberNm(), list.get(0).getMemberNm());
		assertEquals(sample().getRefundTypeCd(), list.get(0).getRefundTypeCd());
		assertEquals(sample().getOccurDt(), list.get(0).getOccurDt());
		assertEquals(sample().getPayDt(), list.get(0).getPayDt());
		assertEquals(sample().getRefundAmt(), list.get(0).getRefundAmt());
		assertEquals(sample().getInterestAmt(), list.get(0).getInterestAmt());
		assertEquals(sample().getTaxAmt(), list.get(0).getTaxAmt());
		assertEquals(sample().getBankCd(), list.get(0).getBankCd());
		assertEquals(sample().getAcctNo(), list.get(0).getAcctNo());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new PyRefundIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new PyRefundIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (PyRefundIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = PyRefundFlow.INIT;
		state = PyRefundFlow.RULE.next("verify", state);
		state = PyRefundFlow.RULE.next("receive", state);
		state = PyRefundFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		PyRefundFlow.RULE.next("complete", PyRefundFlow.INIT);
	}
}
