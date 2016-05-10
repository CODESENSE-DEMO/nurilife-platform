package kr.co.nurilife.nbs.pm.service;

import static org.junit.Assert.assertEquals;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

/**
 * 보험료 계산 회귀 테스트 (요율 변경 시 기대값 갱신 필요)
 */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = "classpath*:egovframework/spring/context-*.xml")
public class PremiumCalcServiceTest {

	@Resource(name = "premiumCalcService")
	private PremiumCalcService premiumCalcService;

	private PmCalcVO vo(String prodCd, String cat, String sex, String birth, String contDt, long sa, int payTerm) {
		PmCalcVO v = new PmCalcVO();
		v.setProdCd(prodCd);
		v.setProdCatCd(cat);
		v.setSexCd(sex);
		v.setBirthDt(birth);
		v.setContDt(contDt);
		v.setSumAssured(sa);
		v.setPayTermYy(payTerm);
		v.setPayCycleCd("01");
		return v;
	}

	@Test
	public void testWholeLife() throws Exception {
		PmCalcVO v = premiumCalcService.calcPremium(vo("L0101", "WL", "1", "19840210", "20240304", 100000000L, 20));
		assertEquals(40, v.getInsAge());
		assertEquals(132910L, v.getFinalPremium());
	}

	@Test
	public void testAnnuity() throws Exception {
		PmCalcVO v = premiumCalcService.calcPremium(vo("A0701", "AN", "1", "19850101", "20240304", 300000L, 10));
		assertEquals(316500L, v.getFinalPremium());
	}

	@Test
	public void testPayCycleYear() throws Exception {
		PmCalcVO v = vo("L0101", "WL", "1", "19840210", "20240304", 100000000L, 20);
		v.setPayCycleCd("12");
		premiumCalcService.calcPremium(v);
		assertEquals(0L, v.getFinalPremium() % 10);
	}
}
