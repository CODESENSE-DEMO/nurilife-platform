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

/** 상담스크립트 : 검증, 산식, 연계파일, 상태 전이 */
public class CtScriptRuleTest {

	private static CtScriptVO sample() {
		CtScriptVO vo = new CtScriptVO();
		vo.setScriptNo("CS000002024001");
		vo.setScriptNm("스크립트명 1");
		vo.setCategoryCd("05");
		vo.setScriptCn("스크립트내용 1");
		vo.setApplyStartDt("20230121");
		vo.setApplyEndDt("20230125");
		vo.setUseCnt("113");
		vo.setVersionNo("VE00005951");
		vo.setMandatoryYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), CtScriptValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		CtScriptVO vo = sample();
		vo.setScriptNo("");
		assertEquals(1, CtScriptValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		CtScriptVO vo = sample();
		vo.setApplyStartDt("20230230");
		assertFalse(CtScriptValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_applyStartDt_applyEndDt() {
		CtScriptVO vo = sample();
		vo.setApplyStartDt(DtUtil.addDays(vo.getApplyEndDt(), 1));
		assertFalse(CtScriptValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		CtScriptIfRecord record = new CtScriptIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<CtScriptVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(CtScriptIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getScriptNo(), list.get(0).getScriptNo());
		assertEquals(sample().getScriptNm(), list.get(0).getScriptNm());
		assertEquals(sample().getCategoryCd(), list.get(0).getCategoryCd());
		assertEquals(sample().getScriptCn(), list.get(0).getScriptCn());
		assertEquals(sample().getApplyStartDt(), list.get(0).getApplyStartDt());
		assertEquals(sample().getApplyEndDt(), list.get(0).getApplyEndDt());
		assertEquals(sample().getUseCnt(), list.get(0).getUseCnt());
		assertEquals(sample().getVersionNo(), list.get(0).getVersionNo());
		assertEquals(sample().getMandatoryYn(), list.get(0).getMandatoryYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new CtScriptIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new CtScriptIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (CtScriptIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = CtScriptFlow.INIT;
		state = CtScriptFlow.RULE.next("allocate", state);
		state = CtScriptFlow.RULE.next("begin", state);
		state = CtScriptFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		CtScriptFlow.RULE.next("finish", CtScriptFlow.INIT);
	}
}
