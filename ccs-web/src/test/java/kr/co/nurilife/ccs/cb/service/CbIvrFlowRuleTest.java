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

/** ARS시나리오 : 검증, 산식, 연계파일, 상태 전이 */
public class CbIvrFlowRuleTest {

	private static CbIvrFlowVO sample() {
		CbIvrFlowVO vo = new CbIvrFlowVO();
		vo.setIvrFlowNo("CIF00002024001");
		vo.setIvrFlowNm("시나리오명 1");
		vo.setVersionNo("VE00002357");
		vo.setApplyStartDt("20220504");
		vo.setApplyEndDt("20220524");
		vo.setNodeCnt("367");
		vo.setTimeoutSec("8");
		vo.setMaxRetryCnt("55");
		vo.setHolidayYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), CbIvrFlowValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		CbIvrFlowVO vo = sample();
		vo.setIvrFlowNo("");
		assertEquals(1, CbIvrFlowValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		CbIvrFlowVO vo = sample();
		vo.setApplyStartDt("20230230");
		assertFalse(CbIvrFlowValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_applyStartDt_applyEndDt() {
		CbIvrFlowVO vo = sample();
		vo.setApplyStartDt(DtUtil.addDays(vo.getApplyEndDt(), 1));
		assertFalse(CbIvrFlowValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		CbIvrFlowIfRecord record = new CbIvrFlowIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<CbIvrFlowVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(CbIvrFlowIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getIvrFlowNo(), list.get(0).getIvrFlowNo());
		assertEquals(sample().getIvrFlowNm(), list.get(0).getIvrFlowNm());
		assertEquals(sample().getVersionNo(), list.get(0).getVersionNo());
		assertEquals(sample().getApplyStartDt(), list.get(0).getApplyStartDt());
		assertEquals(sample().getApplyEndDt(), list.get(0).getApplyEndDt());
		assertEquals(sample().getNodeCnt(), list.get(0).getNodeCnt());
		assertEquals(sample().getTimeoutSec(), list.get(0).getTimeoutSec());
		assertEquals(sample().getMaxRetryCnt(), list.get(0).getMaxRetryCnt());
		assertEquals(sample().getHolidayYn(), list.get(0).getHolidayYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new CbIvrFlowIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new CbIvrFlowIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (CbIvrFlowIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = CbIvrFlowFlow.INIT;
		state = CbIvrFlowFlow.RULE.next("allocate", state);
		state = CbIvrFlowFlow.RULE.next("begin", state);
		state = CbIvrFlowFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		CbIvrFlowFlow.RULE.next("finish", CbIvrFlowFlow.INIT);
	}
}
