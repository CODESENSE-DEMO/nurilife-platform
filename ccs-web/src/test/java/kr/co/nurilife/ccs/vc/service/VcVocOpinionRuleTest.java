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

/** 고객의소리 : 검증, 산식, 연계파일, 상태 전이 */
public class VcVocOpinionRuleTest {

	private static VcVocOpinionVO sample() {
		VcVocOpinionVO vo = new VcVocOpinionVO();
		vo.setVocNo("VVO00002024001");
		vo.setReceiveDt("20221109");
		vo.setCustNm("박도윤");
		vo.setVocTypeCd("03");
		vo.setVocNm("의견제목 1");
		vo.setVocCn("의견내용 1");
		vo.setSatisfyScore("28");
		vo.setDeptCd("DE00004294");
		vo.setReplyDt("20221114");
		vo.setOpenYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), VcVocOpinionValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		VcVocOpinionVO vo = sample();
		vo.setVocNo("");
		assertEquals(1, VcVocOpinionValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		VcVocOpinionVO vo = sample();
		vo.setReceiveDt("20230230");
		assertFalse(VcVocOpinionValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_receiveDt_replyDt() {
		VcVocOpinionVO vo = sample();
		vo.setReceiveDt(DtUtil.addDays(vo.getReplyDt(), 1));
		assertFalse(VcVocOpinionValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		VcVocOpinionIfRecord record = new VcVocOpinionIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<VcVocOpinionVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(VcVocOpinionIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getVocNo(), list.get(0).getVocNo());
		assertEquals(sample().getReceiveDt(), list.get(0).getReceiveDt());
		assertEquals(sample().getCustNm(), list.get(0).getCustNm());
		assertEquals(sample().getVocTypeCd(), list.get(0).getVocTypeCd());
		assertEquals(sample().getVocNm(), list.get(0).getVocNm());
		assertEquals(sample().getVocCn(), list.get(0).getVocCn());
		assertEquals(sample().getSatisfyScore(), list.get(0).getSatisfyScore());
		assertEquals(sample().getDeptCd(), list.get(0).getDeptCd());
		assertEquals(sample().getReplyDt(), list.get(0).getReplyDt());
		assertEquals(sample().getOpenYn(), list.get(0).getOpenYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new VcVocOpinionIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new VcVocOpinionIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (VcVocOpinionIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = VcVocOpinionFlow.INIT;
		state = VcVocOpinionFlow.RULE.next("allocate", state);
		state = VcVocOpinionFlow.RULE.next("begin", state);
		state = VcVocOpinionFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		VcVocOpinionFlow.RULE.next("finish", VcVocOpinionFlow.INIT);
	}
}
