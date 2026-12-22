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

/** 계약이관 : 검증, 산식, 연계파일, 상태 전이 */
public class RmContTransferRuleTest {

	private static RmContTransferVO sample() {
		RmContTransferVO vo = new RmContTransferVO();
		vo.setContTransferNo("RCT00002024001");
		vo.setFromAgentCd("FR005894");
		vo.setToAgentCd("TO009536");
		vo.setTransferDt("20220324");
		vo.setReasonCd("05");
		vo.setContCnt("168");
		vo.setPremAmt("500000");
		vo.setCustAgreeYn("Y");
		vo.setNoticeDt("20220321");
		vo.setTransferNm("이관명 1");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), RmContTransferValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		RmContTransferVO vo = sample();
		vo.setContTransferNo("");
		assertEquals(1, RmContTransferValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		RmContTransferVO vo = sample();
		vo.setTransferDt("20230230");
		assertFalse(RmContTransferValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_noticeDt_transferDt() {
		RmContTransferVO vo = sample();
		vo.setNoticeDt(DtUtil.addDays(vo.getTransferDt(), 1));
		assertFalse(RmContTransferValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		RmContTransferIfRecord record = new RmContTransferIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<RmContTransferVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(RmContTransferIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getContTransferNo(), list.get(0).getContTransferNo());
		assertEquals(sample().getFromAgentCd(), list.get(0).getFromAgentCd());
		assertEquals(sample().getToAgentCd(), list.get(0).getToAgentCd());
		assertEquals(sample().getTransferDt(), list.get(0).getTransferDt());
		assertEquals(sample().getReasonCd(), list.get(0).getReasonCd());
		assertEquals(sample().getContCnt(), list.get(0).getContCnt());
		assertEquals(sample().getPremAmt(), list.get(0).getPremAmt());
		assertEquals(sample().getCustAgreeYn(), list.get(0).getCustAgreeYn());
		assertEquals(sample().getNoticeDt(), list.get(0).getNoticeDt());
		assertEquals(sample().getTransferNm(), list.get(0).getTransferNm());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new RmContTransferIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new RmContTransferIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (RmContTransferIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = RmContTransferFlow.INIT;
		state = RmContTransferFlow.RULE.next("assign", state);
		state = RmContTransferFlow.RULE.next("start", state);
		state = RmContTransferFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		RmContTransferFlow.RULE.next("complete", RmContTransferFlow.INIT);
	}
}
