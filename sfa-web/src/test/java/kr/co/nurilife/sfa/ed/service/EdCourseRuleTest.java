package kr.co.nurilife.sfa.ed.service;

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

/** 교육과정 : 검증, 산식, 연계파일, 상태 전이 */
public class EdCourseRuleTest {

	private static EdCourseVO sample() {
		EdCourseVO vo = new EdCourseVO();
		vo.setCourseNo("EC000002024001");
		vo.setCourseNm("과정명 1");
		vo.setCourseTypeCd("05");
		vo.setStartDt("20220610");
		vo.setEndDt("20220627");
		vo.setEduHour("12");
		vo.setCapacityCnt("461");
		vo.setApplyCnt("364");
		vo.setLecturerNm("김민준");
		vo.setCostAmt("1000000");
		vo.setLegalYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), EdCourseValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		EdCourseVO vo = sample();
		vo.setCourseNo("");
		assertEquals(1, EdCourseValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		EdCourseVO vo = sample();
		vo.setStartDt("20230230");
		assertFalse(EdCourseValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_startDt_endDt() {
		EdCourseVO vo = sample();
		vo.setStartDt(DtUtil.addDays(vo.getEndDt(), 1));
		assertFalse(EdCourseValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_applyCnt_capacityCnt() {
		EdCourseVO vo = sample();
		vo.setApplyCnt(AmtUtil.toStr(AmtUtil.toDec(vo.getCapacityCnt()).add(BigDecimal.ONE)));
		assertFalse(EdCourseValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		EdCourseIfRecord record = new EdCourseIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<EdCourseVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(EdCourseIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getCourseNo(), list.get(0).getCourseNo());
		assertEquals(sample().getCourseNm(), list.get(0).getCourseNm());
		assertEquals(sample().getCourseTypeCd(), list.get(0).getCourseTypeCd());
		assertEquals(sample().getStartDt(), list.get(0).getStartDt());
		assertEquals(sample().getEndDt(), list.get(0).getEndDt());
		assertEquals(sample().getEduHour(), list.get(0).getEduHour());
		assertEquals(sample().getCapacityCnt(), list.get(0).getCapacityCnt());
		assertEquals(sample().getApplyCnt(), list.get(0).getApplyCnt());
		assertEquals(sample().getLecturerNm(), list.get(0).getLecturerNm());
		assertEquals(sample().getCostAmt(), list.get(0).getCostAmt());
		assertEquals(sample().getLegalYn(), list.get(0).getLegalYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new EdCourseIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new EdCourseIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (EdCourseIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = EdCourseFlow.INIT;
		state = EdCourseFlow.RULE.next("assign", state);
		state = EdCourseFlow.RULE.next("start", state);
		state = EdCourseFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		EdCourseFlow.RULE.next("complete", EdCourseFlow.INIT);
	}
}
