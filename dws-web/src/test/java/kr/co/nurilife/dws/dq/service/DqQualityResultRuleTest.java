package kr.co.nurilife.dws.dq.service;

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

/** 품질점검결과 : 검증, 산식, 연계파일, 상태 전이 */
public class DqQualityResultRuleTest {

	private static DqQualityResultVO sample() {
		DqQualityResultVO vo = new DqQualityResultVO();
		vo.setDqResultNo("DQR00002024001");
		vo.setDqRuleNo("DQR00002024001");
		vo.setCheckNm("점검명 1");
		vo.setCheckDt("20240410");
		vo.setTotalCnt("114");
		vo.setErrorCnt("57");
		vo.setErrorRate("50");
		vo.setElapsedSec("15");
		vo.setPassYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), DqQualityResultValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		DqQualityResultVO vo = sample();
		vo.setDqResultNo("");
		assertEquals(1, DqQualityResultValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		DqQualityResultVO vo = sample();
		vo.setCheckDt("20230230");
		assertFalse(DqQualityResultValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_errorCnt_totalCnt() {
		DqQualityResultVO vo = sample();
		vo.setErrorCnt(AmtUtil.toStr(AmtUtil.toDec(vo.getTotalCnt()).add(BigDecimal.ONE)));
		assertFalse(DqQualityResultValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_errorRate_errorCnt() {
		DqQualityResultVO vo = sample();
		vo.setErrorRate(AmtUtil.toStr(AmtUtil.divide(AmtUtil.toDec(vo.getErrorCnt()).multiply(new BigDecimal("100")), AmtUtil.toDec(vo.getTotalCnt()), 3).add(BigDecimal.ONE)));
		assertFalse(DqQualityResultValidator.validate(vo).isEmpty());
	}

	@Test
	public void 산식계산_errorRate() {
		DqQualityResultVO vo = sample();
		vo.setErrorRate("0");
		DqQualityResultValidator.calculate(vo);
		assertEquals("50", vo.getErrorRate());
		assertTrue(DqQualityResultValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		DqQualityResultIfRecord record = new DqQualityResultIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<DqQualityResultVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(DqQualityResultIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getDqResultNo(), list.get(0).getDqResultNo());
		assertEquals(sample().getDqRuleNo(), list.get(0).getDqRuleNo());
		assertEquals(sample().getCheckNm(), list.get(0).getCheckNm());
		assertEquals(sample().getCheckDt(), list.get(0).getCheckDt());
		assertEquals(sample().getTotalCnt(), list.get(0).getTotalCnt());
		assertEquals(sample().getErrorCnt(), list.get(0).getErrorCnt());
		assertEquals(sample().getErrorRate(), list.get(0).getErrorRate());
		assertEquals(sample().getElapsedSec(), list.get(0).getElapsedSec());
		assertEquals(sample().getPassYn(), list.get(0).getPassYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new DqQualityResultIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new DqQualityResultIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (DqQualityResultIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = DqQualityResultFlow.INIT;
		state = DqQualityResultFlow.RULE.next("extract", state);
		state = DqQualityResultFlow.RULE.next("cleanse", state);
		state = DqQualityResultFlow.RULE.next("load", state);
		state = DqQualityResultFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		DqQualityResultFlow.RULE.next("verify", DqQualityResultFlow.INIT);
	}
}
