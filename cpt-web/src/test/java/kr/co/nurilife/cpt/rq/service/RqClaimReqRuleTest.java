package kr.co.nurilife.cpt.rq.service;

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

/** 보험금청구 : 검증, 산식, 연계파일, 상태 전이 */
public class RqClaimReqRuleTest {

	private static RqClaimReqVO sample() {
		RqClaimReqVO vo = new RqClaimReqVO();
		vo.setClaimReqNo("RCR00002024001");
		vo.setContNo("CO00008949");
		vo.setMemberNo("MM000002024001");
		vo.setInsuredNm("김민준");
		vo.setAccidentDt("20230404");
		vo.setClaimTypeCd("05");
		vo.setHospitalNm("의료기관명 1");
		vo.setDiseaseCd("DI6962");
		vo.setClaimAmt("1000000");
		vo.setReceiveDt("20230423");
		vo.setBankCd("658");
		vo.setAcctNo("AC00004504");
		vo.setSimpleYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), RqClaimReqValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		RqClaimReqVO vo = sample();
		vo.setClaimReqNo("");
		assertEquals(1, RqClaimReqValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		RqClaimReqVO vo = sample();
		vo.setAccidentDt("20230230");
		assertFalse(RqClaimReqValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_accidentDt_receiveDt() {
		RqClaimReqVO vo = sample();
		vo.setAccidentDt(DtUtil.addDays(vo.getReceiveDt(), 1));
		assertFalse(RqClaimReqValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		RqClaimReqIfRecord record = new RqClaimReqIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<RqClaimReqVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(RqClaimReqIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getClaimReqNo(), list.get(0).getClaimReqNo());
		assertEquals(sample().getContNo(), list.get(0).getContNo());
		assertEquals(sample().getMemberNo(), list.get(0).getMemberNo());
		assertEquals(sample().getInsuredNm(), list.get(0).getInsuredNm());
		assertEquals(sample().getAccidentDt(), list.get(0).getAccidentDt());
		assertEquals(sample().getClaimTypeCd(), list.get(0).getClaimTypeCd());
		assertEquals(sample().getHospitalNm(), list.get(0).getHospitalNm());
		assertEquals(sample().getDiseaseCd(), list.get(0).getDiseaseCd());
		assertEquals(sample().getClaimAmt(), list.get(0).getClaimAmt());
		assertEquals(sample().getReceiveDt(), list.get(0).getReceiveDt());
		assertEquals(sample().getBankCd(), list.get(0).getBankCd());
		assertEquals(sample().getAcctNo(), list.get(0).getAcctNo());
		assertEquals(sample().getSimpleYn(), list.get(0).getSimpleYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new RqClaimReqIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new RqClaimReqIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (RqClaimReqIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = RqClaimReqFlow.INIT;
		state = RqClaimReqFlow.RULE.next("verify", state);
		state = RqClaimReqFlow.RULE.next("receive", state);
		state = RqClaimReqFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		RqClaimReqFlow.RULE.next("complete", RqClaimReqFlow.INIT);
	}
}
