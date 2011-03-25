package kr.co.nurilife.nbs.uw.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.nb.service.NbContractService;
import kr.co.nurilife.nbs.nb.service.NbContractVO;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.transaction.annotation.Transactional;

/**
 * 자동심사 회귀 테스트 (샘플 데이터 db/data.sql 의 NB20240304xxxx 시나리오)
 */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = "classpath*:egovframework/spring/context-*.xml")
@Transactional
public class UwJudgeServiceTest {

	@Resource(name = "uwJudgeService")
	private UwJudgeService uwJudgeService;

	@Resource(name = "nbContractService")
	private NbContractService nbContractService;

	private UwResultVO sim(String contNo) throws Exception {
		return uwJudgeService.simulate(contNo);
	}

	private boolean hasReason(UwResultVO r, String code) {
		for (String[] x : r.getReasons()) {
			if (x[0].equals(code)) {
				return true;
			}
		}
		return false;
	}

	@Test
	public void testNormal() throws Exception {
		UwResultVO r = sim("NB202403040001");
		assertEquals(UwConst.RESULT_NORMAL, r.getResultCd());
		assertEquals(UwConst.GRADE_PREFER, r.getGradeCd());
	}

	@Test
	public void testBmiReject() throws Exception {
		UwResultVO r = sim("NB202403040002");
		assertEquals(UwConst.RESULT_REJECT, r.getResultCd());
		assertTrue(hasReason(r, "UWC11"));
	}

	@Test
	public void testBmiSubstandard() throws Exception {
		UwResultVO r = sim("NB202403040012");
		assertEquals(UwConst.RESULT_COND, r.getResultCd());
		assertEquals(UwConst.GRADE_SUBSTD, r.getGradeCd());
		assertEquals(25, r.getExtraRate());
	}

	@Test
	public void testHypertension() throws Exception {
		UwResultVO r = sim("NB202403040003");
		assertEquals(UwConst.RESULT_COND, r.getResultCd());
		assertEquals(25, r.getExtraRate());
	}

	@Test
	public void testMinorDeathCover() throws Exception {
		assertTrue(hasReason(sim("NB202403040005"), "UWC03"));
	}

	@Test
	public void testForeigner() throws Exception {
		UwResultVO r = sim("NB202403040007");
		assertEquals(UwConst.RESULT_REJECT, r.getResultCd());
		assertTrue(hasReason(r, "UWC06"));
	}

	@Test
	public void testJobGrade5() throws Exception {
		assertTrue(hasReason(sim("NB202403040008"), "UWC20"));
	}

	@Test
	public void testSimpleUw() throws Exception {
		assertEquals(UwConst.RESULT_REJECT, sim("NB202403040009").getResultCd());
	}

	@Test
	public void testMedicalTarget() throws Exception {
		UwResultVO r = sim("NB202403040013");
		assertEquals(UwConst.RESULT_HOLD, r.getResultCd());
		assertTrue(hasReason(r, "UWC50"));
	}

	@Test
	public void testFetus() throws Exception {
		assertTrue(hasReason(sim("NB202403040014"), "H0602PB"));
	}

	@Test
	public void testMrDuplicate() throws Exception {
		assertTrue(hasReason(sim("NB202403040015"), "H0504P8"));
	}

	@Test
	public void testJudgeSave() throws Exception {
		UwResultVO r = uwJudgeService.judge("NB202403040012", "TEST");
		assertEquals(UwConst.RESULT_COND, r.getResultCd());
		NbContractVO p = new NbContractVO();
		p.setContNo("NB202403040012");
		NbContractVO vo = nbContractService.selectNbContract(p);
		assertEquals(UwConst.STAT_JUDGED, vo.getStatCd());
		assertEquals("25", vo.getExtraRate());
	}
}
