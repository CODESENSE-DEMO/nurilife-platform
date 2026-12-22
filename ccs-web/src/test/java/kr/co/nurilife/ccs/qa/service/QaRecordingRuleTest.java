package kr.co.nurilife.ccs.qa.service;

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

/** 녹취 : 검증, 산식, 연계파일, 상태 전이 */
public class QaRecordingRuleTest {

	private static QaRecordingVO sample() {
		QaRecordingVO vo = new QaRecordingVO();
		vo.setRecordNo("QR000002024001");
		vo.setCallNo("CIC00002024001");
		vo.setRecordDt("20240802");
		vo.setAgentNm("최지우");
		vo.setFilePathNm("파일경로명 1");
		vo.setPlaySec("25");
		vo.setFileSize("1");
		vo.setRetentionDt("20240828");
		vo.setEncryptYn("N");
		vo.setSttYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), QaRecordingValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		QaRecordingVO vo = sample();
		vo.setRecordNo("");
		assertEquals(1, QaRecordingValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		QaRecordingVO vo = sample();
		vo.setRecordDt("20230230");
		assertFalse(QaRecordingValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_recordDt_retentionDt() {
		QaRecordingVO vo = sample();
		vo.setRecordDt(DtUtil.addDays(vo.getRetentionDt(), 1));
		assertFalse(QaRecordingValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		QaRecordingIfRecord record = new QaRecordingIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<QaRecordingVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(QaRecordingIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getRecordNo(), list.get(0).getRecordNo());
		assertEquals(sample().getCallNo(), list.get(0).getCallNo());
		assertEquals(sample().getRecordDt(), list.get(0).getRecordDt());
		assertEquals(sample().getAgentNm(), list.get(0).getAgentNm());
		assertEquals(sample().getFilePathNm(), list.get(0).getFilePathNm());
		assertEquals(sample().getPlaySec(), list.get(0).getPlaySec());
		assertEquals(sample().getFileSize(), list.get(0).getFileSize());
		assertEquals(sample().getRetentionDt(), list.get(0).getRetentionDt());
		assertEquals(sample().getEncryptYn(), list.get(0).getEncryptYn());
		assertEquals(sample().getSttYn(), list.get(0).getSttYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new QaRecordingIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new QaRecordingIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (QaRecordingIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = QaRecordingFlow.INIT;
		state = QaRecordingFlow.RULE.next("allocate", state);
		state = QaRecordingFlow.RULE.next("begin", state);
		state = QaRecordingFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		QaRecordingFlow.RULE.next("finish", QaRecordingFlow.INIT);
	}
}
