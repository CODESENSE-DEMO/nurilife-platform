package kr.co.nurilife.ccs.ct.service;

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

/** 지식정보 : 검증, 산식, 연계파일, 상태 전이 */
public class CtKnowledgeRuleTest {

	private static CtKnowledgeVO sample() {
		CtKnowledgeVO vo = new CtKnowledgeVO();
		vo.setKnowNo("CK000002024001");
		vo.setKnowNm("지식제목 1");
		vo.setCategoryCd("04");
		vo.setKnowCn("지식내용 1");
		vo.setWriterId("user01");
		vo.setWriteDt("20230104");
		vo.setExpireDt("20230112");
		vo.setViewCnt("338");
		vo.setRecommendCnt("169");
		vo.setOpenYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), CtKnowledgeValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		CtKnowledgeVO vo = sample();
		vo.setKnowNo("");
		assertEquals(1, CtKnowledgeValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		CtKnowledgeVO vo = sample();
		vo.setWriteDt("20230230");
		assertFalse(CtKnowledgeValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_writeDt_expireDt() {
		CtKnowledgeVO vo = sample();
		vo.setWriteDt(DtUtil.addDays(vo.getExpireDt(), 1));
		assertFalse(CtKnowledgeValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_recommendCnt_viewCnt() {
		CtKnowledgeVO vo = sample();
		vo.setRecommendCnt(AmtUtil.toStr(AmtUtil.toDec(vo.getViewCnt()).add(BigDecimal.ONE)));
		assertFalse(CtKnowledgeValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		CtKnowledgeIfRecord record = new CtKnowledgeIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<CtKnowledgeVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(CtKnowledgeIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getKnowNo(), list.get(0).getKnowNo());
		assertEquals(sample().getKnowNm(), list.get(0).getKnowNm());
		assertEquals(sample().getCategoryCd(), list.get(0).getCategoryCd());
		assertEquals(sample().getKnowCn(), list.get(0).getKnowCn());
		assertEquals(sample().getWriterId(), list.get(0).getWriterId());
		assertEquals(sample().getWriteDt(), list.get(0).getWriteDt());
		assertEquals(sample().getExpireDt(), list.get(0).getExpireDt());
		assertEquals(sample().getViewCnt(), list.get(0).getViewCnt());
		assertEquals(sample().getRecommendCnt(), list.get(0).getRecommendCnt());
		assertEquals(sample().getOpenYn(), list.get(0).getOpenYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new CtKnowledgeIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new CtKnowledgeIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (CtKnowledgeIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = CtKnowledgeFlow.INIT;
		state = CtKnowledgeFlow.RULE.next("allocate", state);
		state = CtKnowledgeFlow.RULE.next("begin", state);
		state = CtKnowledgeFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		CtKnowledgeFlow.RULE.next("finish", CtKnowledgeFlow.INIT);
	}
}
