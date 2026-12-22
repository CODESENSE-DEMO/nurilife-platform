package kr.co.nurilife.dws.dq.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 품질규칙 : 검증, 산식, 연계파일, 상태 전이 */
public class DqQualityRuleRuleTest {

	private static DqQualityRuleVO sample() {
		DqQualityRuleVO vo = new DqQualityRuleVO();
		vo.setDqRuleNo("DQR00002024001");
		vo.setDqRuleNm("규칙명 1");
		vo.setRuleTypeCd("02");
		vo.setTableNm("테이블명 1");
		vo.setColumnNm("컬럼명 1");
		vo.setRuleSqlCn("점검조건 1");
		vo.setThresholdRate("11.4");
		vo.setApplyDt("20240717");
		vo.setSeverityCd("1");
		vo.setAutoFixYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), DqQualityRuleValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		DqQualityRuleVO vo = sample();
		vo.setDqRuleNo("");
		assertEquals(1, DqQualityRuleValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		DqQualityRuleVO vo = sample();
		vo.setApplyDt("20230230");
		assertFalse(DqQualityRuleValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		DqQualityRuleIfRecord record = new DqQualityRuleIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<DqQualityRuleVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(DqQualityRuleIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getDqRuleNo(), list.get(0).getDqRuleNo());
		assertEquals(sample().getDqRuleNm(), list.get(0).getDqRuleNm());
		assertEquals(sample().getRuleTypeCd(), list.get(0).getRuleTypeCd());
		assertEquals(sample().getTableNm(), list.get(0).getTableNm());
		assertEquals(sample().getColumnNm(), list.get(0).getColumnNm());
		assertEquals(sample().getRuleSqlCn(), list.get(0).getRuleSqlCn());
		assertEquals(sample().getThresholdRate(), list.get(0).getThresholdRate());
		assertEquals(sample().getApplyDt(), list.get(0).getApplyDt());
		assertEquals(sample().getSeverityCd(), list.get(0).getSeverityCd());
		assertEquals(sample().getAutoFixYn(), list.get(0).getAutoFixYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new DqQualityRuleIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new DqQualityRuleIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (DqQualityRuleIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = DqQualityRuleFlow.INIT;
		state = DqQualityRuleFlow.RULE.next("extract", state);
		state = DqQualityRuleFlow.RULE.next("cleanse", state);
		state = DqQualityRuleFlow.RULE.next("load", state);
		state = DqQualityRuleFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		DqQualityRuleFlow.RULE.next("verify", DqQualityRuleFlow.INIT);
	}
}
