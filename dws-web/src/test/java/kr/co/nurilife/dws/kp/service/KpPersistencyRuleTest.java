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

/** 유지율지표 : 검증, 산식, 연계파일, 상태 전이 */
public class KpPersistencyRuleTest {

	private static KpPersistencyVO sample() {
		KpPersistencyVO vo = new KpPersistencyVO();
		vo.setPersistNo("KP000002024001");
		vo.setPersistNm("산출명 1");
		vo.setBaseYm("202211");
		vo.setBaseDt("20221101");
		vo.setTermMm("11");
		vo.setStartCnt("485");
		vo.setKeepCnt("58");
		vo.setStartAmt("500000");
		vo.setKeepAmt("500000");
		vo.setPersistRate("100");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), KpPersistencyValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		KpPersistencyVO vo = sample();
		vo.setPersistNo("");
		assertEquals(1, KpPersistencyValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		KpPersistencyVO vo = sample();
		vo.setBaseDt("20230230");
		assertFalse(KpPersistencyValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_keepCnt_startCnt() {
		KpPersistencyVO vo = sample();
		vo.setKeepCnt(AmtUtil.toStr(AmtUtil.toDec(vo.getStartCnt()).add(BigDecimal.ONE)));
		assertFalse(KpPersistencyValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_keepAmt_startAmt() {
		KpPersistencyVO vo = sample();
		vo.setKeepAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getStartAmt()).add(BigDecimal.ONE)));
		assertFalse(KpPersistencyValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_persistRate_keepAmt() {
		KpPersistencyVO vo = sample();
		vo.setPersistRate(AmtUtil.toStr(AmtUtil.divide(AmtUtil.toDec(vo.getKeepAmt()).multiply(new BigDecimal("100")), AmtUtil.toDec(vo.getStartAmt()), 3).add(BigDecimal.ONE)));
		assertFalse(KpPersistencyValidator.validate(vo).isEmpty());
	}

	@Test
	public void 산식계산_persistRate() {
		KpPersistencyVO vo = sample();
		vo.setPersistRate("0");
		KpPersistencyValidator.calculate(vo);
		assertEquals("100", vo.getPersistRate());
		assertTrue(KpPersistencyValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		KpPersistencyIfRecord record = new KpPersistencyIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<KpPersistencyVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(KpPersistencyIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getPersistNo(), list.get(0).getPersistNo());
		assertEquals(sample().getPersistNm(), list.get(0).getPersistNm());
		assertEquals(sample().getBaseYm(), list.get(0).getBaseYm());
		assertEquals(sample().getBaseDt(), list.get(0).getBaseDt());
		assertEquals(sample().getTermMm(), list.get(0).getTermMm());
		assertEquals(sample().getStartCnt(), list.get(0).getStartCnt());
		assertEquals(sample().getKeepCnt(), list.get(0).getKeepCnt());
		assertEquals(sample().getStartAmt(), list.get(0).getStartAmt());
		assertEquals(sample().getKeepAmt(), list.get(0).getKeepAmt());
		assertEquals(sample().getPersistRate(), list.get(0).getPersistRate());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new KpPersistencyIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new KpPersistencyIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (KpPersistencyIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = KpPersistencyFlow.INIT;
		state = KpPersistencyFlow.RULE.next("extract", state);
		state = KpPersistencyFlow.RULE.next("cleanse", state);
		state = KpPersistencyFlow.RULE.next("load", state);
		state = KpPersistencyFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		KpPersistencyFlow.RULE.next("verify", KpPersistencyFlow.INIT);
	}
}
