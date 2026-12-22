package kr.co.nurilife.ccs.cb.service;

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

/** 아웃바운드콜 : 검증, 산식, 연계파일, 상태 전이 */
public class CbOutCallRuleTest {

	private static CbOutCallVO sample() {
		CbOutCallVO vo = new CbOutCallVO();
		vo.setOutCallNo("COC00002024001");
		vo.setCallDt("20230406");
		vo.setCampNo("CA00007501");
		vo.setCustNo("CU00002238");
		vo.setCustNm("김민준");
		vo.setTelNo("010-4476-8407");
		vo.setTryCnt("470");
		vo.setTalkSec("14");
		vo.setResultCd("05");
		vo.setNextCallDt("20230407");
		vo.setDncYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), CbOutCallValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		CbOutCallVO vo = sample();
		vo.setOutCallNo("");
		assertEquals(1, CbOutCallValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		CbOutCallVO vo = sample();
		vo.setCallDt("20230230");
		assertFalse(CbOutCallValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_callDt_nextCallDt() {
		CbOutCallVO vo = sample();
		vo.setCallDt(DtUtil.addDays(vo.getNextCallDt(), 1));
		assertFalse(CbOutCallValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		CbOutCallIfRecord record = new CbOutCallIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<CbOutCallVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(CbOutCallIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getOutCallNo(), list.get(0).getOutCallNo());
		assertEquals(sample().getCallDt(), list.get(0).getCallDt());
		assertEquals(sample().getCampNo(), list.get(0).getCampNo());
		assertEquals(sample().getCustNo(), list.get(0).getCustNo());
		assertEquals(sample().getCustNm(), list.get(0).getCustNm());
		assertEquals(sample().getTelNo(), list.get(0).getTelNo());
		assertEquals(sample().getTryCnt(), list.get(0).getTryCnt());
		assertEquals(sample().getTalkSec(), list.get(0).getTalkSec());
		assertEquals(sample().getResultCd(), list.get(0).getResultCd());
		assertEquals(sample().getNextCallDt(), list.get(0).getNextCallDt());
		assertEquals(sample().getDncYn(), list.get(0).getDncYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new CbOutCallIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new CbOutCallIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (CbOutCallIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = CbOutCallFlow.INIT;
		state = CbOutCallFlow.RULE.next("allocate", state);
		state = CbOutCallFlow.RULE.next("begin", state);
		state = CbOutCallFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		CbOutCallFlow.RULE.next("finish", CbOutCallFlow.INIT);
	}
}
