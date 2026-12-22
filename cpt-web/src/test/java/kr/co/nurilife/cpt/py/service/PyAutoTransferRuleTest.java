package kr.co.nurilife.cpt.py.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;

import org.junit.Test;

/** 자동이체신청 : 검증, 산식, 연계파일, 상태 전이 */
public class PyAutoTransferRuleTest {

	private static PyAutoTransferVO sample() {
		PyAutoTransferVO vo = new PyAutoTransferVO();
		vo.setAutoTransferNo("PAT00002024001");
		vo.setContNo("CO00001911");
		vo.setDepositorNm("김민준");
		vo.setBankCd("263");
		vo.setAcctNo("AC00000553");
		vo.setTransferDay("9");
		vo.setReqDt("20240104");
		vo.setApplyDt("20240113");
		vo.setAgreeFileYn("Y");
		vo.setResultCd("03");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), PyAutoTransferValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		PyAutoTransferVO vo = sample();
		vo.setAutoTransferNo("");
		assertEquals(1, PyAutoTransferValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		PyAutoTransferVO vo = sample();
		vo.setReqDt("20230230");
		assertFalse(PyAutoTransferValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_reqDt_applyDt() {
		PyAutoTransferVO vo = sample();
		vo.setReqDt(DtUtil.addDays(vo.getApplyDt(), 1));
		assertFalse(PyAutoTransferValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		PyAutoTransferIfRecord record = new PyAutoTransferIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<PyAutoTransferVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(PyAutoTransferIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getAutoTransferNo(), list.get(0).getAutoTransferNo());
		assertEquals(sample().getContNo(), list.get(0).getContNo());
		assertEquals(sample().getDepositorNm(), list.get(0).getDepositorNm());
		assertEquals(sample().getBankCd(), list.get(0).getBankCd());
		assertEquals(sample().getAcctNo(), list.get(0).getAcctNo());
		assertEquals(sample().getTransferDay(), list.get(0).getTransferDay());
		assertEquals(sample().getReqDt(), list.get(0).getReqDt());
		assertEquals(sample().getApplyDt(), list.get(0).getApplyDt());
		assertEquals(sample().getAgreeFileYn(), list.get(0).getAgreeFileYn());
		assertEquals(sample().getResultCd(), list.get(0).getResultCd());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new PyAutoTransferIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new PyAutoTransferIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (PyAutoTransferIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = PyAutoTransferFlow.INIT;
		state = PyAutoTransferFlow.RULE.next("verify", state);
		state = PyAutoTransferFlow.RULE.next("receive", state);
		state = PyAutoTransferFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		PyAutoTransferFlow.RULE.next("complete", PyAutoTransferFlow.INIT);
	}
}
