package kr.co.nurilife.dws.st.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 원천파일 : 검증, 산식, 연계파일, 상태 전이 */
public class StSourceFileRuleTest {

	private static StSourceFileVO sample() {
		StSourceFileVO vo = new StSourceFileVO();
		vo.setSrcFileNo("SSF00002024001");
		vo.setFileNm("파일명 1");
		vo.setSrcSysCd("SR2623");
		vo.setReceiveDt("20220828");
		vo.setLineCnt("133");
		vo.setFileSize("2");
		vo.setChecksumVal("체크섬 1");
		vo.setEncodingCd("03");
		vo.setLayoutVer("LA00004361");
		vo.setCompressYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), StSourceFileValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		StSourceFileVO vo = sample();
		vo.setSrcFileNo("");
		assertEquals(1, StSourceFileValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		StSourceFileVO vo = sample();
		vo.setReceiveDt("20230230");
		assertFalse(StSourceFileValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		StSourceFileIfRecord record = new StSourceFileIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<StSourceFileVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(StSourceFileIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getSrcFileNo(), list.get(0).getSrcFileNo());
		assertEquals(sample().getFileNm(), list.get(0).getFileNm());
		assertEquals(sample().getSrcSysCd(), list.get(0).getSrcSysCd());
		assertEquals(sample().getReceiveDt(), list.get(0).getReceiveDt());
		assertEquals(sample().getLineCnt(), list.get(0).getLineCnt());
		assertEquals(sample().getFileSize(), list.get(0).getFileSize());
		assertEquals(sample().getChecksumVal(), list.get(0).getChecksumVal());
		assertEquals(sample().getEncodingCd(), list.get(0).getEncodingCd());
		assertEquals(sample().getLayoutVer(), list.get(0).getLayoutVer());
		assertEquals(sample().getCompressYn(), list.get(0).getCompressYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new StSourceFileIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new StSourceFileIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (StSourceFileIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = StSourceFileFlow.INIT;
		state = StSourceFileFlow.RULE.next("extract", state);
		state = StSourceFileFlow.RULE.next("cleanse", state);
		state = StSourceFileFlow.RULE.next("load", state);
		state = StSourceFileFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		StSourceFileFlow.RULE.next("verify", StSourceFileFlow.INIT);
	}
}
