package kr.co.nurilife.fis.gl.service;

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

/** 결산작업 : 검증, 산식, 연계파일, 상태 전이 */
public class GlClosingRuleTest {

	private static GlClosingVO sample() {
		GlClosingVO vo = new GlClosingVO();
		vo.setClosingNo("GC000002024001");
		vo.setClosingYm("202202");
		vo.setClosingTypeCd("02");
		vo.setClosingNm("결산작업명 1");
		vo.setWorkOrdr("15");
		vo.setPlanDt("20220207");
		vo.setFinishDt("20220217");
		vo.setTargetCnt("4");
		vo.setProfitAmt("1000000");
		vo.setForceYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), GlClosingValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		GlClosingVO vo = sample();
		vo.setClosingNo("");
		assertEquals(1, GlClosingValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		GlClosingVO vo = sample();
		vo.setPlanDt("20230230");
		assertFalse(GlClosingValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_planDt_finishDt() {
		GlClosingVO vo = sample();
		vo.setPlanDt(DtUtil.addDays(vo.getFinishDt(), 1));
		assertFalse(GlClosingValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		GlClosingIfRecord record = new GlClosingIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<GlClosingVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(GlClosingIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getClosingNo(), list.get(0).getClosingNo());
		assertEquals(sample().getClosingYm(), list.get(0).getClosingYm());
		assertEquals(sample().getClosingTypeCd(), list.get(0).getClosingTypeCd());
		assertEquals(sample().getClosingNm(), list.get(0).getClosingNm());
		assertEquals(sample().getWorkOrdr(), list.get(0).getWorkOrdr());
		assertEquals(sample().getPlanDt(), list.get(0).getPlanDt());
		assertEquals(sample().getFinishDt(), list.get(0).getFinishDt());
		assertEquals(sample().getTargetCnt(), list.get(0).getTargetCnt());
		assertEquals(sample().getProfitAmt(), list.get(0).getProfitAmt());
		assertEquals(sample().getForceYn(), list.get(0).getForceYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new GlClosingIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new GlClosingIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (GlClosingIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = GlClosingFlow.INIT;
		state = GlClosingFlow.RULE.next("requestAprv", state);
		state = GlClosingFlow.RULE.next("approve", state);
		state = GlClosingFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		GlClosingFlow.RULE.next("post", GlClosingFlow.INIT);
	}
}
