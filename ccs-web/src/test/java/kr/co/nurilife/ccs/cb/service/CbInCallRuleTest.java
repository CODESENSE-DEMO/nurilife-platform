package kr.co.nurilife.ccs.cb.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 인바운드콜 : 검증, 산식, 연계파일, 상태 전이 */
public class CbInCallRuleTest {

	private static CbInCallVO sample() {
		CbInCallVO vo = new CbInCallVO();
		vo.setCallNo("CIC00002024001");
		vo.setCallDt("20230720");
		vo.setCallTm("100753");
		vo.setCallerTelNo("010-9980-8487");
		vo.setCustNo("CU00007449");
		vo.setCustNm("이서연");
		vo.setIvrMenuCd("04");
		vo.setWaitSec("25");
		vo.setTalkSec("17");
		vo.setAgentId("user01");
		vo.setAbandonYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), CbInCallValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		CbInCallVO vo = sample();
		vo.setCallNo("");
		assertEquals(1, CbInCallValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		CbInCallVO vo = sample();
		vo.setCallDt("20230230");
		assertFalse(CbInCallValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		CbInCallIfRecord record = new CbInCallIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<CbInCallVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(CbInCallIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getCallNo(), list.get(0).getCallNo());
		assertEquals(sample().getCallDt(), list.get(0).getCallDt());
		assertEquals(sample().getCallTm(), list.get(0).getCallTm());
		assertEquals(sample().getCallerTelNo(), list.get(0).getCallerTelNo());
		assertEquals(sample().getCustNo(), list.get(0).getCustNo());
		assertEquals(sample().getCustNm(), list.get(0).getCustNm());
		assertEquals(sample().getIvrMenuCd(), list.get(0).getIvrMenuCd());
		assertEquals(sample().getWaitSec(), list.get(0).getWaitSec());
		assertEquals(sample().getTalkSec(), list.get(0).getTalkSec());
		assertEquals(sample().getAgentId(), list.get(0).getAgentId());
		assertEquals(sample().getAbandonYn(), list.get(0).getAbandonYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new CbInCallIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new CbInCallIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (CbInCallIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = CbInCallFlow.INIT;
		state = CbInCallFlow.RULE.next("allocate", state);
		state = CbInCallFlow.RULE.next("begin", state);
		state = CbInCallFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		CbInCallFlow.RULE.next("finish", CbInCallFlow.INIT);
	}
}
