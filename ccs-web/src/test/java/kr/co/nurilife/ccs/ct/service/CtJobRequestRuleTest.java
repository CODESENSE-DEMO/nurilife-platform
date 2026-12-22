package kr.co.nurilife.ccs.ct.service;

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

/** 업무의뢰 : 검증, 산식, 연계파일, 상태 전이 */
public class CtJobRequestRuleTest {

	private static CtJobRequestVO sample() {
		CtJobRequestVO vo = new CtJobRequestVO();
		vo.setJobReqNo("CJR00002024001");
		vo.setReqDt("20230801");
		vo.setReqDeptCd("RE00005115");
		vo.setProcDeptCd("PR00006183");
		vo.setJobReqNm("의뢰제목 1");
		vo.setJobTypeCd("02");
		vo.setDueDt("20230819");
		vo.setFinishDt("20230818");
		vo.setUrgentYn("N");
		vo.setDelayDays("27");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), CtJobRequestValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		CtJobRequestVO vo = sample();
		vo.setJobReqNo("");
		assertEquals(1, CtJobRequestValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		CtJobRequestVO vo = sample();
		vo.setReqDt("20230230");
		assertFalse(CtJobRequestValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_reqDt_dueDt() {
		CtJobRequestVO vo = sample();
		vo.setReqDt(DtUtil.addDays(vo.getDueDt(), 1));
		assertFalse(CtJobRequestValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_reqDt_finishDt() {
		CtJobRequestVO vo = sample();
		vo.setReqDt(DtUtil.addDays(vo.getFinishDt(), 1));
		assertFalse(CtJobRequestValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		CtJobRequestIfRecord record = new CtJobRequestIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<CtJobRequestVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(CtJobRequestIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getJobReqNo(), list.get(0).getJobReqNo());
		assertEquals(sample().getReqDt(), list.get(0).getReqDt());
		assertEquals(sample().getReqDeptCd(), list.get(0).getReqDeptCd());
		assertEquals(sample().getProcDeptCd(), list.get(0).getProcDeptCd());
		assertEquals(sample().getJobReqNm(), list.get(0).getJobReqNm());
		assertEquals(sample().getJobTypeCd(), list.get(0).getJobTypeCd());
		assertEquals(sample().getDueDt(), list.get(0).getDueDt());
		assertEquals(sample().getFinishDt(), list.get(0).getFinishDt());
		assertEquals(sample().getUrgentYn(), list.get(0).getUrgentYn());
		assertEquals(sample().getDelayDays(), list.get(0).getDelayDays());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new CtJobRequestIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new CtJobRequestIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (CtJobRequestIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = CtJobRequestFlow.INIT;
		state = CtJobRequestFlow.RULE.next("allocate", state);
		state = CtJobRequestFlow.RULE.next("begin", state);
		state = CtJobRequestFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		CtJobRequestFlow.RULE.next("finish", CtJobRequestFlow.INIT);
	}
}
