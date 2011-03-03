package kr.co.nurilife.nbs.cmm.service.impl;

import static org.junit.Assert.assertEquals;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

/**
 * iBatis 2 월간 리포트 (상품 40개 UNION ALL)
 */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = "classpath*:egovframework/spring/context-*.xml")
public class CmmStatDAOTest {

	@Resource(name = "cmmStatDAO")
	private CmmStatDAO cmmStatDAO;

	@Test
	public void testMonthlyReport() throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("baseYm", "202403");
		param.put("sortColumn", "PROD_CD");
		List<Map<String, Object>> list = cmmStatDAO.selectMonthlyReport(param);
		assertEquals(40, list.size());
		assertEquals("A0701", list.get(0).get("prodCd"));
	}
}
