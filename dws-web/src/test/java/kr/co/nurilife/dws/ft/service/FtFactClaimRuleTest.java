package kr.co.nurilife.dws.ft.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.AmtUtil;

import org.junit.Test;

/** 보험금팩트 : 검증, 산식, 연계파일, 상태 전이 */
public class FtFactClaimRuleTest {

	private static FtFactClaimVO sample() {
		FtFactClaimVO vo = new FtFactClaimVO();
		vo.setFactClaimNo("FFC00002024001");
		vo.setBaseDt("20220121");
		vo.setClaimNo("CL00002386");
		vo.setProdKey("DDP00002024001");
		vo.setClaimNm("청구명 1");
		vo.setClaimCnt("198");
		vo.setClaimAmt("500000");
		vo.setPayAmt("500000");
		vo.setRejectAmt("0");
		vo.setProcDays("28");
		vo.setSurveyYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), FtFactClaimValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		FtFactClaimVO vo = sample();
		vo.setFactClaimNo("");
		assertEquals(1, FtFactClaimValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		FtFactClaimVO vo = sample();
		vo.setBaseDt("20230230");
		assertFalse(FtFactClaimValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_rejectAmt_claimAmt() {
		FtFactClaimVO vo = sample();
		vo.setRejectAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getClaimAmt()).subtract(AmtUtil.toDec(vo.getPayAmt())).add(BigDecimal.ONE)));
		assertFalse(FtFactClaimValidator.validate(vo).isEmpty());
	}

	@Test
	public void 산식계산_rejectAmt() {
		FtFactClaimVO vo = sample();
		vo.setRejectAmt("0");
		FtFactClaimValidator.calculate(vo);
		assertEquals("0", vo.getRejectAmt());
		assertTrue(FtFactClaimValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_payAmt_claimAmt() {
		FtFactClaimVO vo = sample();
		vo.setPayAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getClaimAmt()).add(BigDecimal.ONE)));
		assertFalse(FtFactClaimValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		FtFactClaimIfRecord record = new FtFactClaimIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<FtFactClaimVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(FtFactClaimIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getFactClaimNo(), list.get(0).getFactClaimNo());
		assertEquals(sample().getBaseDt(), list.get(0).getBaseDt());
		assertEquals(sample().getClaimNo(), list.get(0).getClaimNo());
		assertEquals(sample().getProdKey(), list.get(0).getProdKey());
		assertEquals(sample().getClaimNm(), list.get(0).getClaimNm());
		assertEquals(sample().getClaimCnt(), list.get(0).getClaimCnt());
		assertEquals(sample().getClaimAmt(), list.get(0).getClaimAmt());
		assertEquals(sample().getPayAmt(), list.get(0).getPayAmt());
		assertEquals(sample().getRejectAmt(), list.get(0).getRejectAmt());
		assertEquals(sample().getProcDays(), list.get(0).getProcDays());
		assertEquals(sample().getSurveyYn(), list.get(0).getSurveyYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new FtFactClaimIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new FtFactClaimIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (FtFactClaimIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = FtFactClaimFlow.INIT;
		state = FtFactClaimFlow.RULE.next("extract", state);
		state = FtFactClaimFlow.RULE.next("cleanse", state);
		state = FtFactClaimFlow.RULE.next("load", state);
		state = FtFactClaimFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		FtFactClaimFlow.RULE.next("verify", FtFactClaimFlow.INIT);
	}
}
