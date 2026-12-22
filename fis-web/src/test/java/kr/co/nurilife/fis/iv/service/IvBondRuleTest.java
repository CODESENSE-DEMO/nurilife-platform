package kr.co.nurilife.fis.iv.service;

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

/** 채권투자 : 검증, 산식, 연계파일, 상태 전이 */
public class IvBondRuleTest {

	private static IvBondVO sample() {
		IvBondVO vo = new IvBondVO();
		vo.setBondNo("IB000002024001");
		vo.setBondNm("종목명 1");
		vo.setIssuerNm("발행기관명 1");
		vo.setIssueDt("20231108");
		vo.setMaturityDt("20231127");
		vo.setFaceAmt("300000");
		vo.setBuyAmt("2500000");
		vo.setCouponRate("20.3");
		vo.setYieldRate("2.5");
		vo.setCreditGradeCd("01");
		vo.setIntCycleMm("13");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), IvBondValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		IvBondVO vo = sample();
		vo.setBondNo("");
		assertEquals(1, IvBondValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		IvBondVO vo = sample();
		vo.setIssueDt("20230230");
		assertFalse(IvBondValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_issueDt_maturityDt() {
		IvBondVO vo = sample();
		vo.setIssueDt(DtUtil.addDays(vo.getMaturityDt(), 1));
		assertFalse(IvBondValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		IvBondIfRecord record = new IvBondIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<IvBondVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(IvBondIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getBondNo(), list.get(0).getBondNo());
		assertEquals(sample().getBondNm(), list.get(0).getBondNm());
		assertEquals(sample().getIssuerNm(), list.get(0).getIssuerNm());
		assertEquals(sample().getIssueDt(), list.get(0).getIssueDt());
		assertEquals(sample().getMaturityDt(), list.get(0).getMaturityDt());
		assertEquals(sample().getFaceAmt(), list.get(0).getFaceAmt());
		assertEquals(sample().getBuyAmt(), list.get(0).getBuyAmt());
		assertEquals(sample().getCouponRate(), list.get(0).getCouponRate());
		assertEquals(sample().getYieldRate(), list.get(0).getYieldRate());
		assertEquals(sample().getCreditGradeCd(), list.get(0).getCreditGradeCd());
		assertEquals(sample().getIntCycleMm(), list.get(0).getIntCycleMm());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new IvBondIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new IvBondIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (IvBondIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = IvBondFlow.INIT;
		state = IvBondFlow.RULE.next("requestAprv", state);
		state = IvBondFlow.RULE.next("approve", state);
		state = IvBondFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		IvBondFlow.RULE.next("post", IvBondFlow.INIT);
	}
}
