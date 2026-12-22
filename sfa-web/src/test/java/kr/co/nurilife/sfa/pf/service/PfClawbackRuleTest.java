package kr.co.nurilife.sfa.pf.service;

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

/** 환수 : 검증, 산식, 연계파일, 상태 전이 */
public class PfClawbackRuleTest {

	private static PfClawbackVO sample() {
		PfClawbackVO vo = new PfClawbackVO();
		vo.setClawbackNo("PC000002024001");
		vo.setAgentCd("AG004871");
		vo.setAgentNm("최지우");
		vo.setContNo("CO00002826");
		vo.setOccurDt("20221219");
		vo.setReasonCd("02");
		vo.setPaidCommAmt("500000");
		vo.setClawbackAmt("100000");
		vo.setCollectAmt("50000");
		vo.setInstallCnt("63");
		vo.setGuaranteeUseYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), PfClawbackValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		PfClawbackVO vo = sample();
		vo.setClawbackNo("");
		assertEquals(1, PfClawbackValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		PfClawbackVO vo = sample();
		vo.setOccurDt("20230230");
		assertFalse(PfClawbackValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_clawbackAmt_paidCommAmt() {
		PfClawbackVO vo = sample();
		vo.setClawbackAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getPaidCommAmt()).add(BigDecimal.ONE)));
		assertFalse(PfClawbackValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_collectAmt_clawbackAmt() {
		PfClawbackVO vo = sample();
		vo.setCollectAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getClawbackAmt()).add(BigDecimal.ONE)));
		assertFalse(PfClawbackValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		PfClawbackIfRecord record = new PfClawbackIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<PfClawbackVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(PfClawbackIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getClawbackNo(), list.get(0).getClawbackNo());
		assertEquals(sample().getAgentCd(), list.get(0).getAgentCd());
		assertEquals(sample().getAgentNm(), list.get(0).getAgentNm());
		assertEquals(sample().getContNo(), list.get(0).getContNo());
		assertEquals(sample().getOccurDt(), list.get(0).getOccurDt());
		assertEquals(sample().getReasonCd(), list.get(0).getReasonCd());
		assertEquals(sample().getPaidCommAmt(), list.get(0).getPaidCommAmt());
		assertEquals(sample().getClawbackAmt(), list.get(0).getClawbackAmt());
		assertEquals(sample().getCollectAmt(), list.get(0).getCollectAmt());
		assertEquals(sample().getInstallCnt(), list.get(0).getInstallCnt());
		assertEquals(sample().getGuaranteeUseYn(), list.get(0).getGuaranteeUseYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new PfClawbackIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new PfClawbackIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (PfClawbackIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = PfClawbackFlow.INIT;
		state = PfClawbackFlow.RULE.next("assign", state);
		state = PfClawbackFlow.RULE.next("start", state);
		state = PfClawbackFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		PfClawbackFlow.RULE.next("complete", PfClawbackFlow.INIT);
	}
}
