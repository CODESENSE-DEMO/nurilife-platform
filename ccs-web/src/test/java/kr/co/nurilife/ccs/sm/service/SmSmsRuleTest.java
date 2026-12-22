package kr.co.nurilife.ccs.sm.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 문자발송 : 검증, 산식, 연계파일, 상태 전이 */
public class SmSmsRuleTest {

	private static SmSmsVO sample() {
		SmSmsVO vo = new SmSmsVO();
		vo.setSmsNo("SS000002024001");
		vo.setSendDt("20220211");
		vo.setSendTm("163526");
		vo.setRecvTelNo("010-7028-8990");
		vo.setCustNm("최지우");
		vo.setTemplateCd("TE00005531");
		vo.setMsgCn("메시지내용 1");
		vo.setMsgTypeCd("04");
		vo.setUnitAmt("300000");
		vo.setResultCd("04");
		vo.setAdYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), SmSmsValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		SmSmsVO vo = sample();
		vo.setSmsNo("");
		assertEquals(1, SmSmsValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		SmSmsVO vo = sample();
		vo.setSendDt("20230230");
		assertFalse(SmSmsValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		SmSmsIfRecord record = new SmSmsIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<SmSmsVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(SmSmsIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getSmsNo(), list.get(0).getSmsNo());
		assertEquals(sample().getSendDt(), list.get(0).getSendDt());
		assertEquals(sample().getSendTm(), list.get(0).getSendTm());
		assertEquals(sample().getRecvTelNo(), list.get(0).getRecvTelNo());
		assertEquals(sample().getCustNm(), list.get(0).getCustNm());
		assertEquals(sample().getTemplateCd(), list.get(0).getTemplateCd());
		assertEquals(sample().getMsgCn(), list.get(0).getMsgCn());
		assertEquals(sample().getMsgTypeCd(), list.get(0).getMsgTypeCd());
		assertEquals(sample().getUnitAmt(), list.get(0).getUnitAmt());
		assertEquals(sample().getResultCd(), list.get(0).getResultCd());
		assertEquals(sample().getAdYn(), list.get(0).getAdYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new SmSmsIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new SmSmsIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (SmSmsIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = SmSmsFlow.INIT;
		state = SmSmsFlow.RULE.next("allocate", state);
		state = SmSmsFlow.RULE.next("begin", state);
		state = SmSmsFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		SmSmsFlow.RULE.next("finish", SmSmsFlow.INIT);
	}
}
