package kr.co.nurilife.cpt.py.service;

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

/** 온라인납입 : 검증, 산식, 연계파일, 상태 전이 */
public class PyOnlinePayRuleTest {

	private static PyOnlinePayVO sample() {
		PyOnlinePayVO vo = new PyOnlinePayVO();
		vo.setOnlinePayNo("POP00002024001");
		vo.setContNo("CO00003712");
		vo.setMemberNm("이서연");
		vo.setPayDt("20221028");
		vo.setPayMethodCd("05");
		vo.setPayTimes("14");
		vo.setPremAmt("100000");
		vo.setDiscAmt("50000");
		vo.setPayAmt("50000");
		vo.setPgTranNo("PG00002055");
		vo.setCancelYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), PyOnlinePayValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		PyOnlinePayVO vo = sample();
		vo.setOnlinePayNo("");
		assertEquals(1, PyOnlinePayValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		PyOnlinePayVO vo = sample();
		vo.setPayDt("20230230");
		assertFalse(PyOnlinePayValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_payAmt_premAmt() {
		PyOnlinePayVO vo = sample();
		vo.setPayAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getPremAmt()).subtract(AmtUtil.toDec(vo.getDiscAmt())).add(BigDecimal.ONE)));
		assertFalse(PyOnlinePayValidator.validate(vo).isEmpty());
	}

	@Test
	public void 산식계산_payAmt() {
		PyOnlinePayVO vo = sample();
		vo.setPayAmt("0");
		PyOnlinePayValidator.calculate(vo);
		assertEquals("50000", vo.getPayAmt());
		assertTrue(PyOnlinePayValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_discAmt_premAmt() {
		PyOnlinePayVO vo = sample();
		vo.setDiscAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getPremAmt()).add(BigDecimal.ONE)));
		assertFalse(PyOnlinePayValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		PyOnlinePayIfRecord record = new PyOnlinePayIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<PyOnlinePayVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(PyOnlinePayIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getOnlinePayNo(), list.get(0).getOnlinePayNo());
		assertEquals(sample().getContNo(), list.get(0).getContNo());
		assertEquals(sample().getMemberNm(), list.get(0).getMemberNm());
		assertEquals(sample().getPayDt(), list.get(0).getPayDt());
		assertEquals(sample().getPayMethodCd(), list.get(0).getPayMethodCd());
		assertEquals(sample().getPayTimes(), list.get(0).getPayTimes());
		assertEquals(sample().getPremAmt(), list.get(0).getPremAmt());
		assertEquals(sample().getDiscAmt(), list.get(0).getDiscAmt());
		assertEquals(sample().getPayAmt(), list.get(0).getPayAmt());
		assertEquals(sample().getPgTranNo(), list.get(0).getPgTranNo());
		assertEquals(sample().getCancelYn(), list.get(0).getCancelYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new PyOnlinePayIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new PyOnlinePayIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (PyOnlinePayIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = PyOnlinePayFlow.INIT;
		state = PyOnlinePayFlow.RULE.next("verify", state);
		state = PyOnlinePayFlow.RULE.next("receive", state);
		state = PyOnlinePayFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		PyOnlinePayFlow.RULE.next("complete", PyOnlinePayFlow.INIT);
	}
}
