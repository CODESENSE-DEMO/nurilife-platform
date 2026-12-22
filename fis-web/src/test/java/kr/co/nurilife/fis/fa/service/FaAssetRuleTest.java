package kr.co.nurilife.fis.fa.service;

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

/** 고정자산 : 검증, 산식, 연계파일, 상태 전이 */
public class FaAssetRuleTest {

	private static FaAssetVO sample() {
		FaAssetVO vo = new FaAssetVO();
		vo.setAssetNo("FA000002024001");
		vo.setAssetNm("자산명 1");
		vo.setAssetTypeCd("01");
		vo.setAcquireDt("20231018");
		vo.setAcquireAmt("300000");
		vo.setResidualAmt("300000");
		vo.setUsefulYy("1");
		vo.setDeprMethodCd("04");
		vo.setDeprAccumAmt("0");
		vo.setLocationNm("설치장소 1");
		vo.setInsureYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), FaAssetValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		FaAssetVO vo = sample();
		vo.setAssetNo("");
		assertEquals(1, FaAssetValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		FaAssetVO vo = sample();
		vo.setAcquireDt("20230230");
		assertFalse(FaAssetValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_residualAmt_acquireAmt() {
		FaAssetVO vo = sample();
		vo.setResidualAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getAcquireAmt()).add(BigDecimal.ONE)));
		assertFalse(FaAssetValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_deprAccumAmt_acquireAmt() {
		FaAssetVO vo = sample();
		vo.setDeprAccumAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getAcquireAmt()).subtract(AmtUtil.toDec(vo.getResidualAmt())).add(BigDecimal.ONE)));
		assertFalse(FaAssetValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		FaAssetIfRecord record = new FaAssetIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<FaAssetVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(FaAssetIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getAssetNo(), list.get(0).getAssetNo());
		assertEquals(sample().getAssetNm(), list.get(0).getAssetNm());
		assertEquals(sample().getAssetTypeCd(), list.get(0).getAssetTypeCd());
		assertEquals(sample().getAcquireDt(), list.get(0).getAcquireDt());
		assertEquals(sample().getAcquireAmt(), list.get(0).getAcquireAmt());
		assertEquals(sample().getResidualAmt(), list.get(0).getResidualAmt());
		assertEquals(sample().getUsefulYy(), list.get(0).getUsefulYy());
		assertEquals(sample().getDeprMethodCd(), list.get(0).getDeprMethodCd());
		assertEquals(sample().getDeprAccumAmt(), list.get(0).getDeprAccumAmt());
		assertEquals(sample().getLocationNm(), list.get(0).getLocationNm());
		assertEquals(sample().getInsureYn(), list.get(0).getInsureYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new FaAssetIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new FaAssetIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (FaAssetIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = FaAssetFlow.INIT;
		state = FaAssetFlow.RULE.next("requestAprv", state);
		state = FaAssetFlow.RULE.next("approve", state);
		state = FaAssetFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		FaAssetFlow.RULE.next("post", FaAssetFlow.INIT);
	}
}
