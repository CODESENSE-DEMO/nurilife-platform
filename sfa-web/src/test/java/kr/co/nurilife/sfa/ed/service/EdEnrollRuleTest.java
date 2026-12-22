package kr.co.nurilife.sfa.ed.service;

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

/** 수강신청 : 검증, 산식, 연계파일, 상태 전이 */
public class EdEnrollRuleTest {

	private static EdEnrollVO sample() {
		EdEnrollVO vo = new EdEnrollVO();
		vo.setEnrollNo("EE000002024001");
		vo.setCourseNo("EC000002024001");
		vo.setAgentCd("AG006226");
		vo.setAgentNm("김민준");
		vo.setApplyDt("20220105");
		vo.setAttendRate("19.5");
		vo.setScore("16");
		vo.setPassYn("N");
		vo.setCertNo("CE00004135");
		vo.setFinishDt("20220117");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), EdEnrollValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		EdEnrollVO vo = sample();
		vo.setEnrollNo("");
		assertEquals(1, EdEnrollValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		EdEnrollVO vo = sample();
		vo.setApplyDt("20230230");
		assertFalse(EdEnrollValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_applyDt_finishDt() {
		EdEnrollVO vo = sample();
		vo.setApplyDt(DtUtil.addDays(vo.getFinishDt(), 1));
		assertFalse(EdEnrollValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		EdEnrollIfRecord record = new EdEnrollIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<EdEnrollVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(EdEnrollIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getEnrollNo(), list.get(0).getEnrollNo());
		assertEquals(sample().getCourseNo(), list.get(0).getCourseNo());
		assertEquals(sample().getAgentCd(), list.get(0).getAgentCd());
		assertEquals(sample().getAgentNm(), list.get(0).getAgentNm());
		assertEquals(sample().getApplyDt(), list.get(0).getApplyDt());
		assertEquals(sample().getAttendRate(), list.get(0).getAttendRate());
		assertEquals(sample().getScore(), list.get(0).getScore());
		assertEquals(sample().getPassYn(), list.get(0).getPassYn());
		assertEquals(sample().getCertNo(), list.get(0).getCertNo());
		assertEquals(sample().getFinishDt(), list.get(0).getFinishDt());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new EdEnrollIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new EdEnrollIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (EdEnrollIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = EdEnrollFlow.INIT;
		state = EdEnrollFlow.RULE.next("assign", state);
		state = EdEnrollFlow.RULE.next("start", state);
		state = EdEnrollFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		EdEnrollFlow.RULE.next("complete", EdEnrollFlow.INIT);
	}
}
