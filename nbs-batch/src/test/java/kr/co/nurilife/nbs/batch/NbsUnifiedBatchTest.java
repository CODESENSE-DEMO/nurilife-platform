package kr.co.nurilife.nbs.batch;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Map;


import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

/**
 * 통합 배치 전체 실행 테스트 (모든 상품/업무 메서드의 SQL 이 H2 에서 실행되는지 확인)
 */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = "classpath:batch-context.xml")
public class NbsUnifiedBatchTest {

	@Autowired
	private NbsUnifiedBatch batch;

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Test
	public void testRunAll() throws Exception {
		Map<String, Integer> r = batch.run("ALL", "20240331");
		assertEquals(Integer.valueOf(0), r.get("ERROR"));
		assertTrue(r.get("STAT") > 0);
		assertTrue(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM TB_BT_SURRENDER_VALUE", Integer.class) > 0);
	}

	@Test
	public void testRerunIsIdempotent() throws Exception {
		batch.run("SURRENDER", "20240331");
		int first = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM TB_BT_SURRENDER_VALUE WHERE BASE_YM = '202403'", Integer.class);
		batch.run("SURRENDER", "20240331");
		int second = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM TB_BT_SURRENDER_VALUE WHERE BASE_YM = '202403'", Integer.class);
		assertEquals(first, second);
	}

	@Test
	public void testUtil() {
		assertEquals(14, BatchUtil.diffMonths("20230110", "20240331"));
		assertEquals(40, BatchUtil.getManAge("19840210", "20240304"));
		assertTrue(!BatchUtil.isValidDate("20250229"));
	}
}
