package kr.co.nurilife.dws.ft.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 수입보험료팩트 : 검증, 산식, 연계파일, 상태 전이 */
public class FtFactPremiumRuleTest {

	private static FtFactPremiumVO sample() {
		FtFactPremiumVO vo = new FtFactPremiumVO();
		vo.setFactPremNo("FFP00002024001");
		vo.setBaseDt("20230914");
		vo.setProdKey("DDP00002024001");
		vo.setChannelCd("03");
		vo.setPremNm("보험료구분명 1");
		vo.setFirstPremAmt("3000000");
		vo.setContPremAmt("500000");
		vo.setUnpaidAmt("2500000");
		vo.setPayCnt("279");
		vo.setAdjustYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), FtFactPremiumValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		FtFactPremiumVO vo = sample();
		vo.setFactPremNo("");
		assertEquals(1, FtFactPremiumValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		FtFactPremiumVO vo = sample();
		vo.setBaseDt("20230230");
		assertFalse(FtFactPremiumValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		FtFactPremiumIfRecord record = new FtFactPremiumIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<FtFactPremiumVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(FtFactPremiumIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getFactPremNo(), list.get(0).getFactPremNo());
		assertEquals(sample().getBaseDt(), list.get(0).getBaseDt());
		assertEquals(sample().getProdKey(), list.get(0).getProdKey());
		assertEquals(sample().getChannelCd(), list.get(0).getChannelCd());
		assertEquals(sample().getPremNm(), list.get(0).getPremNm());
		assertEquals(sample().getFirstPremAmt(), list.get(0).getFirstPremAmt());
		assertEquals(sample().getContPremAmt(), list.get(0).getContPremAmt());
		assertEquals(sample().getUnpaidAmt(), list.get(0).getUnpaidAmt());
		assertEquals(sample().getPayCnt(), list.get(0).getPayCnt());
		assertEquals(sample().getAdjustYn(), list.get(0).getAdjustYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new FtFactPremiumIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new FtFactPremiumIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (FtFactPremiumIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = FtFactPremiumFlow.INIT;
		state = FtFactPremiumFlow.RULE.next("extract", state);
		state = FtFactPremiumFlow.RULE.next("cleanse", state);
		state = FtFactPremiumFlow.RULE.next("load", state);
		state = FtFactPremiumFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		FtFactPremiumFlow.RULE.next("verify", FtFactPremiumFlow.INIT);
	}
}
