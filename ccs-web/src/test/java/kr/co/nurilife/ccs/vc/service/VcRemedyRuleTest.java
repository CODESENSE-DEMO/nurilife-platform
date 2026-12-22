package kr.co.nurilife.ccs.vc.service;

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

/** 개선과제 : 검증, 산식, 연계파일, 상태 전이 */
public class VcRemedyRuleTest {

	private static VcRemedyVO sample() {
		VcRemedyVO vo = new VcRemedyVO();
		vo.setRemedyNo("VR000002024001");
		vo.setRemedyNm("과제명 1");
		vo.setDeptCd("DE00003578");
		vo.setPlanStartDt("20230416");
		vo.setPlanEndDt("20230423");
		vo.setProgressRate("11.2");
		vo.setCostAmt("1000000");
		vo.setEffectAmt("1000000");
		vo.setGradeCd("4");
		vo.setReportYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), VcRemedyValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		VcRemedyVO vo = sample();
		vo.setRemedyNo("");
		assertEquals(1, VcRemedyValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		VcRemedyVO vo = sample();
		vo.setPlanStartDt("20230230");
		assertFalse(VcRemedyValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_planStartDt_planEndDt() {
		VcRemedyVO vo = sample();
		vo.setPlanStartDt(DtUtil.addDays(vo.getPlanEndDt(), 1));
		assertFalse(VcRemedyValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		VcRemedyIfRecord record = new VcRemedyIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<VcRemedyVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(VcRemedyIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getRemedyNo(), list.get(0).getRemedyNo());
		assertEquals(sample().getRemedyNm(), list.get(0).getRemedyNm());
		assertEquals(sample().getDeptCd(), list.get(0).getDeptCd());
		assertEquals(sample().getPlanStartDt(), list.get(0).getPlanStartDt());
		assertEquals(sample().getPlanEndDt(), list.get(0).getPlanEndDt());
		assertEquals(sample().getProgressRate(), list.get(0).getProgressRate());
		assertEquals(sample().getCostAmt(), list.get(0).getCostAmt());
		assertEquals(sample().getEffectAmt(), list.get(0).getEffectAmt());
		assertEquals(sample().getGradeCd(), list.get(0).getGradeCd());
		assertEquals(sample().getReportYn(), list.get(0).getReportYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new VcRemedyIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new VcRemedyIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (VcRemedyIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = VcRemedyFlow.INIT;
		state = VcRemedyFlow.RULE.next("allocate", state);
		state = VcRemedyFlow.RULE.next("begin", state);
		state = VcRemedyFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		VcRemedyFlow.RULE.next("finish", VcRemedyFlow.INIT);
	}
}
