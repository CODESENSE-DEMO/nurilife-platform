package kr.co.nurilife.fis.gl.service;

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

import org.junit.Test;

/** 회계전표 : 검증, 산식, 연계파일, 상태 전이 */
public class GlSlipRuleTest {

	private static GlSlipVO sample() {
		GlSlipVO vo = new GlSlipVO();
		vo.setSlipNo("GS000002024001");
		vo.setSlipDt("20230818");
		vo.setSlipTypeCd("02");
		vo.setAcctUnitCd("AC9268");
		vo.setDeptCd("DE00000502");
		vo.setSlipNm("전표제목 1");
		vo.setDebitAmt("500000");
		vo.setCreditAmt("500000");
		vo.setCurrCd("EUR");
		vo.setExchRate("26.9");
		vo.setRevSlipYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), GlSlipValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		GlSlipVO vo = sample();
		vo.setSlipNo("");
		assertEquals(1, GlSlipValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		GlSlipVO vo = sample();
		vo.setSlipDt("20230230");
		assertFalse(GlSlipValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_debitAmt_creditAmt() {
		GlSlipVO vo = sample();
		vo.setDebitAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getCreditAmt()).add(BigDecimal.ONE)));
		assertFalse(GlSlipValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		GlSlipIfRecord record = new GlSlipIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<GlSlipVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(GlSlipIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getSlipNo(), list.get(0).getSlipNo());
		assertEquals(sample().getSlipDt(), list.get(0).getSlipDt());
		assertEquals(sample().getSlipTypeCd(), list.get(0).getSlipTypeCd());
		assertEquals(sample().getAcctUnitCd(), list.get(0).getAcctUnitCd());
		assertEquals(sample().getDeptCd(), list.get(0).getDeptCd());
		assertEquals(sample().getSlipNm(), list.get(0).getSlipNm());
		assertEquals(sample().getDebitAmt(), list.get(0).getDebitAmt());
		assertEquals(sample().getCreditAmt(), list.get(0).getCreditAmt());
		assertEquals(sample().getCurrCd(), list.get(0).getCurrCd());
		assertEquals(sample().getExchRate(), list.get(0).getExchRate());
		assertEquals(sample().getRevSlipYn(), list.get(0).getRevSlipYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new GlSlipIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new GlSlipIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (GlSlipIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = GlSlipFlow.INIT;
		state = GlSlipFlow.RULE.next("requestAprv", state);
		state = GlSlipFlow.RULE.next("approve", state);
		state = GlSlipFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		GlSlipFlow.RULE.next("post", GlSlipFlow.INIT);
	}
}
