package kr.co.nurilife.ccs.vc.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;

import org.junit.Test;

/** 분쟁조정 : 검증, 산식, 연계파일, 상태 전이 */
public class VcDisputeRuleTest {

	private static VcDisputeVO sample() {
		VcDisputeVO vo = new VcDisputeVO();
		vo.setDisputeNo("VD000002024001");
		vo.setComplaintNo("VC000002024001");
		vo.setApplyDt("20220913");
		vo.setApplicantNm("이서연");
		vo.setDisputeTypeCd("05");
		vo.setClaimAmt("100000");
		vo.setMediateAmt("50000");
		vo.setMediateDt("20220916");
		vo.setAcceptYn("Y");
		vo.setLawsuitYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), VcDisputeValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		VcDisputeVO vo = sample();
		vo.setDisputeNo("");
		assertEquals(1, VcDisputeValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		VcDisputeVO vo = sample();
		vo.setApplyDt("20230230");
		assertFalse(VcDisputeValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_mediateAmt_claimAmt() {
		VcDisputeVO vo = sample();
		vo.setMediateAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getClaimAmt()).add(BigDecimal.ONE)));
		assertFalse(VcDisputeValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_applyDt_mediateDt() {
		VcDisputeVO vo = sample();
		vo.setApplyDt(DtUtil.addDays(vo.getMediateDt(), 1));
		assertFalse(VcDisputeValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		VcDisputeIfRecord record = new VcDisputeIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<VcDisputeVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(VcDisputeIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getDisputeNo(), list.get(0).getDisputeNo());
		assertEquals(sample().getComplaintNo(), list.get(0).getComplaintNo());
		assertEquals(sample().getApplyDt(), list.get(0).getApplyDt());
		assertEquals(sample().getApplicantNm(), list.get(0).getApplicantNm());
		assertEquals(sample().getDisputeTypeCd(), list.get(0).getDisputeTypeCd());
		assertEquals(sample().getClaimAmt(), list.get(0).getClaimAmt());
		assertEquals(sample().getMediateAmt(), list.get(0).getMediateAmt());
		assertEquals(sample().getMediateDt(), list.get(0).getMediateDt());
		assertEquals(sample().getAcceptYn(), list.get(0).getAcceptYn());
		assertEquals(sample().getLawsuitYn(), list.get(0).getLawsuitYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new VcDisputeIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new VcDisputeIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (VcDisputeIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = VcDisputeFlow.INIT;
		state = VcDisputeFlow.RULE.next("allocate", state);
		state = VcDisputeFlow.RULE.next("begin", state);
		state = VcDisputeFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		VcDisputeFlow.RULE.next("finish", VcDisputeFlow.INIT);
	}
}
