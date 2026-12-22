package kr.co.nurilife.dws.kp.service;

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

/** 리스크지표 : 검증, 산식, 연계파일, 상태 전이 */
public class KpRiskIndexRuleTest {

	private static KpRiskIndexVO sample() {
		KpRiskIndexVO vo = new KpRiskIndexVO();
		vo.setRiskNo("KRI00002024001");
		vo.setRiskNm("리스크명 1");
		vo.setRiskTypeCd("03");
		vo.setBaseDt("20220718");
		vo.setExposureAmt("100000");
		vo.setRiskAmt("50000");
		vo.setLimitAmt("3000000");
		vo.setUsageRate("3.333");
		vo.setConfidenceRate("11.2");
		vo.setBreachYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), KpRiskIndexValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		KpRiskIndexVO vo = sample();
		vo.setRiskNo("");
		assertEquals(1, KpRiskIndexValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		KpRiskIndexVO vo = sample();
		vo.setBaseDt("20230230");
		assertFalse(KpRiskIndexValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_riskAmt_exposureAmt() {
		KpRiskIndexVO vo = sample();
		vo.setRiskAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getExposureAmt()).add(BigDecimal.ONE)));
		assertFalse(KpRiskIndexValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_usageRate_exposureAmt() {
		KpRiskIndexVO vo = sample();
		vo.setUsageRate(AmtUtil.toStr(AmtUtil.divide(AmtUtil.toDec(vo.getExposureAmt()).multiply(new BigDecimal("100")), AmtUtil.toDec(vo.getLimitAmt()), 3).add(BigDecimal.ONE)));
		assertFalse(KpRiskIndexValidator.validate(vo).isEmpty());
	}

	@Test
	public void 산식계산_usageRate() {
		KpRiskIndexVO vo = sample();
		vo.setUsageRate("0");
		KpRiskIndexValidator.calculate(vo);
		assertEquals("3.333", vo.getUsageRate());
		assertTrue(KpRiskIndexValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		KpRiskIndexIfRecord record = new KpRiskIndexIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<KpRiskIndexVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(KpRiskIndexIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getRiskNo(), list.get(0).getRiskNo());
		assertEquals(sample().getRiskNm(), list.get(0).getRiskNm());
		assertEquals(sample().getRiskTypeCd(), list.get(0).getRiskTypeCd());
		assertEquals(sample().getBaseDt(), list.get(0).getBaseDt());
		assertEquals(sample().getExposureAmt(), list.get(0).getExposureAmt());
		assertEquals(sample().getRiskAmt(), list.get(0).getRiskAmt());
		assertEquals(sample().getLimitAmt(), list.get(0).getLimitAmt());
		assertEquals(sample().getUsageRate(), list.get(0).getUsageRate());
		assertEquals(sample().getConfidenceRate(), list.get(0).getConfidenceRate());
		assertEquals(sample().getBreachYn(), list.get(0).getBreachYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new KpRiskIndexIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new KpRiskIndexIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (KpRiskIndexIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = KpRiskIndexFlow.INIT;
		state = KpRiskIndexFlow.RULE.next("extract", state);
		state = KpRiskIndexFlow.RULE.next("cleanse", state);
		state = KpRiskIndexFlow.RULE.next("load", state);
		state = KpRiskIndexFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		KpRiskIndexFlow.RULE.next("verify", KpRiskIndexFlow.INIT);
	}
}
