package kr.co.nurilife.sfa.ac.service;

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

/** 고객메모 : 검증, 산식, 연계파일, 상태 전이 */
public class AcCustNoteRuleTest {

	private static AcCustNoteVO sample() {
		AcCustNoteVO vo = new AcCustNoteVO();
		vo.setNoteNo("ACN00002024001");
		vo.setCustNo("CU00001670");
		vo.setCustNm("이서연");
		vo.setAgentCd("AG009456");
		vo.setNoteDt("20240614");
		vo.setNoteTypeCd("01");
		vo.setNoteCn("메모내용 1");
		vo.setImportantYn("N");
		vo.setFollowUpDt("20240622");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), AcCustNoteValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		AcCustNoteVO vo = sample();
		vo.setNoteNo("");
		assertEquals(1, AcCustNoteValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		AcCustNoteVO vo = sample();
		vo.setNoteDt("20230230");
		assertFalse(AcCustNoteValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_noteDt_followUpDt() {
		AcCustNoteVO vo = sample();
		vo.setNoteDt(DtUtil.addDays(vo.getFollowUpDt(), 1));
		assertFalse(AcCustNoteValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		AcCustNoteIfRecord record = new AcCustNoteIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<AcCustNoteVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(AcCustNoteIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getNoteNo(), list.get(0).getNoteNo());
		assertEquals(sample().getCustNo(), list.get(0).getCustNo());
		assertEquals(sample().getCustNm(), list.get(0).getCustNm());
		assertEquals(sample().getAgentCd(), list.get(0).getAgentCd());
		assertEquals(sample().getNoteDt(), list.get(0).getNoteDt());
		assertEquals(sample().getNoteTypeCd(), list.get(0).getNoteTypeCd());
		assertEquals(sample().getNoteCn(), list.get(0).getNoteCn());
		assertEquals(sample().getImportantYn(), list.get(0).getImportantYn());
		assertEquals(sample().getFollowUpDt(), list.get(0).getFollowUpDt());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new AcCustNoteIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new AcCustNoteIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (AcCustNoteIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = AcCustNoteFlow.INIT;
		state = AcCustNoteFlow.RULE.next("assign", state);
		state = AcCustNoteFlow.RULE.next("start", state);
		state = AcCustNoteFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		AcCustNoteFlow.RULE.next("complete", AcCustNoteFlow.INIT);
	}
}
