package kr.co.nurilife.fis.ap.service;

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

/** 거래처 : 검증, 산식, 연계파일, 상태 전이 */
public class ApVendorRuleTest {

	private static ApVendorVO sample() {
		ApVendorVO vo = new ApVendorVO();
		vo.setVendorCd("AV02024001");
		vo.setVendorNm("거래처명 1");
		vo.setBizNo("987-91-00097");
		vo.setCeoNm("김민준");
		vo.setBizTypeNm("업태 1");
		vo.setTelNo("010-7819-3740");
		vo.setZip("46222");
		vo.setAddr("주소 1");
		vo.setCreditLimitAmt("1000000");
		vo.setContractStartDt("20241012");
		vo.setContractEndDt("20241017");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), ApVendorValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		ApVendorVO vo = sample();
		vo.setVendorCd("");
		assertEquals(1, ApVendorValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		ApVendorVO vo = sample();
		vo.setContractStartDt("20230230");
		assertFalse(ApVendorValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_contractStartDt_contractEndDt() {
		ApVendorVO vo = sample();
		vo.setContractStartDt(DtUtil.addDays(vo.getContractEndDt(), 1));
		assertFalse(ApVendorValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		ApVendorIfRecord record = new ApVendorIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<ApVendorVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(ApVendorIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getVendorCd(), list.get(0).getVendorCd());
		assertEquals(sample().getVendorNm(), list.get(0).getVendorNm());
		assertEquals(sample().getBizNo(), list.get(0).getBizNo());
		assertEquals(sample().getCeoNm(), list.get(0).getCeoNm());
		assertEquals(sample().getBizTypeNm(), list.get(0).getBizTypeNm());
		assertEquals(sample().getTelNo(), list.get(0).getTelNo());
		assertEquals(sample().getZip(), list.get(0).getZip());
		assertEquals(sample().getAddr(), list.get(0).getAddr());
		assertEquals(sample().getCreditLimitAmt(), list.get(0).getCreditLimitAmt());
		assertEquals(sample().getContractStartDt(), list.get(0).getContractStartDt());
		assertEquals(sample().getContractEndDt(), list.get(0).getContractEndDt());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new ApVendorIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new ApVendorIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (ApVendorIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = ApVendorFlow.INIT;
		state = ApVendorFlow.RULE.next("requestAprv", state);
		state = ApVendorFlow.RULE.next("approve", state);
		state = ApVendorFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		ApVendorFlow.RULE.next("post", ApVendorFlow.INIT);
	}
}
