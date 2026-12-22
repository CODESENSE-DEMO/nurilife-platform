package kr.co.nurilife.dws.ft.service;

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

/** 계약팩트 : 검증, 산식, 연계파일, 상태 전이 */
public class FtFactContractRuleTest {

	private static FtFactContractVO sample() {
		FtFactContractVO vo = new FtFactContractVO();
		vo.setFactContNo("FFC00002024001");
		vo.setBaseDt("20220606");
		vo.setContNo("CO00008645");
		vo.setProdKey("DDP00002024001");
		vo.setOrgKey("DDO00002024001");
		vo.setContCnt("185");
		vo.setPremAmt("300000");
		vo.setSumAssuredAmt("3000000");
		vo.setPersistMm("11");
		vo.setLapseYn("Y");
		vo.setContNm("계약명 1");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), FtFactContractValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		FtFactContractVO vo = sample();
		vo.setFactContNo("");
		assertEquals(1, FtFactContractValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		FtFactContractVO vo = sample();
		vo.setBaseDt("20230230");
		assertFalse(FtFactContractValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_premAmt_sumAssuredAmt() {
		FtFactContractVO vo = sample();
		vo.setPremAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getSumAssuredAmt()).add(BigDecimal.ONE)));
		assertFalse(FtFactContractValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		FtFactContractIfRecord record = new FtFactContractIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<FtFactContractVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(FtFactContractIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getFactContNo(), list.get(0).getFactContNo());
		assertEquals(sample().getBaseDt(), list.get(0).getBaseDt());
		assertEquals(sample().getContNo(), list.get(0).getContNo());
		assertEquals(sample().getProdKey(), list.get(0).getProdKey());
		assertEquals(sample().getOrgKey(), list.get(0).getOrgKey());
		assertEquals(sample().getContCnt(), list.get(0).getContCnt());
		assertEquals(sample().getPremAmt(), list.get(0).getPremAmt());
		assertEquals(sample().getSumAssuredAmt(), list.get(0).getSumAssuredAmt());
		assertEquals(sample().getPersistMm(), list.get(0).getPersistMm());
		assertEquals(sample().getLapseYn(), list.get(0).getLapseYn());
		assertEquals(sample().getContNm(), list.get(0).getContNm());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new FtFactContractIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new FtFactContractIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (FtFactContractIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = FtFactContractFlow.INIT;
		state = FtFactContractFlow.RULE.next("extract", state);
		state = FtFactContractFlow.RULE.next("cleanse", state);
		state = FtFactContractFlow.RULE.next("load", state);
		state = FtFactContractFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		FtFactContractFlow.RULE.next("verify", FtFactContractFlow.INIT);
	}
}
