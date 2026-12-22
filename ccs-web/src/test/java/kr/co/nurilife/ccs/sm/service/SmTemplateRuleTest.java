package kr.co.nurilife.ccs.sm.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 메시지템플릿 : 검증, 산식, 연계파일, 상태 전이 */
public class SmTemplateRuleTest {

	private static SmTemplateVO sample() {
		SmTemplateVO vo = new SmTemplateVO();
		vo.setTemplateNo("ST000002024001");
		vo.setTemplateNm("템플릿명 1");
		vo.setChannelCd("02");
		vo.setTemplateCn("템플릿내용 1");
		vo.setVarCnt("338");
		vo.setApplyDt("20220305");
		vo.setKakaoKey("KA00004612");
		vo.setReplaceYn("Y");
		vo.setMaxByte("14");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), SmTemplateValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		SmTemplateVO vo = sample();
		vo.setTemplateNo("");
		assertEquals(1, SmTemplateValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		SmTemplateVO vo = sample();
		vo.setApplyDt("20230230");
		assertFalse(SmTemplateValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		SmTemplateIfRecord record = new SmTemplateIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<SmTemplateVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(SmTemplateIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getTemplateNo(), list.get(0).getTemplateNo());
		assertEquals(sample().getTemplateNm(), list.get(0).getTemplateNm());
		assertEquals(sample().getChannelCd(), list.get(0).getChannelCd());
		assertEquals(sample().getTemplateCn(), list.get(0).getTemplateCn());
		assertEquals(sample().getVarCnt(), list.get(0).getVarCnt());
		assertEquals(sample().getApplyDt(), list.get(0).getApplyDt());
		assertEquals(sample().getKakaoKey(), list.get(0).getKakaoKey());
		assertEquals(sample().getReplaceYn(), list.get(0).getReplaceYn());
		assertEquals(sample().getMaxByte(), list.get(0).getMaxByte());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new SmTemplateIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new SmTemplateIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (SmTemplateIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = SmTemplateFlow.INIT;
		state = SmTemplateFlow.RULE.next("allocate", state);
		state = SmTemplateFlow.RULE.next("begin", state);
		state = SmTemplateFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		SmTemplateFlow.RULE.next("finish", SmTemplateFlow.INIT);
	}
}
