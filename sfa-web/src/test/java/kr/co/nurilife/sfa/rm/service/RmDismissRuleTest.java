package kr.co.nurilife.sfa.rm.service;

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

/** 해촉 : 검증, 산식, 연계파일, 상태 전이 */
public class RmDismissRuleTest {

	private static RmDismissVO sample() {
		RmDismissVO vo = new RmDismissVO();
		vo.setDismissNo("RD000002024001");
		vo.setAgentCd("AG003873");
		vo.setAgentNm("김민준");
		vo.setRequestDt("20240803");
		vo.setDismissDt("20240817");
		vo.setReasonCd("05");
		vo.setRemainContCnt("421");
		vo.setTransferAgentCd("TR001623");
		vo.setUnpaidCommAmt("1000000");
		vo.setReturnAmt("500000");
		vo.setBlackYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), RmDismissValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		RmDismissVO vo = sample();
		vo.setDismissNo("");
		assertEquals(1, RmDismissValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		RmDismissVO vo = sample();
		vo.setRequestDt("20230230");
		assertFalse(RmDismissValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_requestDt_dismissDt() {
		RmDismissVO vo = sample();
		vo.setRequestDt(DtUtil.addDays(vo.getDismissDt(), 1));
		assertFalse(RmDismissValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		RmDismissIfRecord record = new RmDismissIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<RmDismissVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(RmDismissIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getDismissNo(), list.get(0).getDismissNo());
		assertEquals(sample().getAgentCd(), list.get(0).getAgentCd());
		assertEquals(sample().getAgentNm(), list.get(0).getAgentNm());
		assertEquals(sample().getRequestDt(), list.get(0).getRequestDt());
		assertEquals(sample().getDismissDt(), list.get(0).getDismissDt());
		assertEquals(sample().getReasonCd(), list.get(0).getReasonCd());
		assertEquals(sample().getRemainContCnt(), list.get(0).getRemainContCnt());
		assertEquals(sample().getTransferAgentCd(), list.get(0).getTransferAgentCd());
		assertEquals(sample().getUnpaidCommAmt(), list.get(0).getUnpaidCommAmt());
		assertEquals(sample().getReturnAmt(), list.get(0).getReturnAmt());
		assertEquals(sample().getBlackYn(), list.get(0).getBlackYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new RmDismissIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new RmDismissIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (RmDismissIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = RmDismissFlow.INIT;
		state = RmDismissFlow.RULE.next("assign", state);
		state = RmDismissFlow.RULE.next("start", state);
		state = RmDismissFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		RmDismissFlow.RULE.next("complete", RmDismissFlow.INIT);
	}
}
