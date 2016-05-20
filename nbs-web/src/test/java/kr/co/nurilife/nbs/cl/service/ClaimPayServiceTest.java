package kr.co.nurilife.nbs.cl.service;

import static org.junit.Assert.assertEquals;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

/**
 * 보험금 지급 계산 회귀 테스트
 */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = "classpath*:egovframework/spring/context-*.xml")
public class ClaimPayServiceTest {

	@Resource(name = "claimPayService")
	private ClaimPayService claimPayService;

	@Test
	public void testCancerExemptPeriod() throws Exception {
		List<Map<String, Object>> rows = claimPayService.calcClaim("CL202302200001");
		assertEquals(1, rows.size());
		assertEquals(0L, ((Number) rows.get(0).get("payAmt")).longValue());
	}

	@Test
	public void testCancerDiagnosis() throws Exception {
		List<Map<String, Object>> rows = claimPayService.calcClaim("CL202403150002");
		assertEquals("R60001", rows.get(0).get("riderCd"));
		assertEquals(50000000L, ((Number) rows.get(0).get("payAmt")).longValue());
	}
}
