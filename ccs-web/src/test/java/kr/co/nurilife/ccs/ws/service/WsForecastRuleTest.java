package kr.co.nurilife.ccs.ws.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 콜예측 : 검증, 산식, 연계파일, 상태 전이 */
public class WsForecastRuleTest {

	private static WsForecastVO sample() {
		WsForecastVO vo = new WsForecastVO();
		vo.setForecastNo("WF000002024001");
		vo.setBaseDt("20220712");
		vo.setTimeSlotCd("02");
		vo.setForecastNm("예측명 1");
		vo.setExpectCnt("241");
		vo.setActualCnt("164");
		vo.setAhtSec("3");
		vo.setNeedAgentCnt("203");
		vo.setErrorRate("25");
		vo.setHolidayYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), WsForecastValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		WsForecastVO vo = sample();
		vo.setForecastNo("");
		assertEquals(1, WsForecastValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		WsForecastVO vo = sample();
		vo.setBaseDt("20230230");
		assertFalse(WsForecastValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		WsForecastIfRecord record = new WsForecastIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<WsForecastVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(WsForecastIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getForecastNo(), list.get(0).getForecastNo());
		assertEquals(sample().getBaseDt(), list.get(0).getBaseDt());
		assertEquals(sample().getTimeSlotCd(), list.get(0).getTimeSlotCd());
		assertEquals(sample().getForecastNm(), list.get(0).getForecastNm());
		assertEquals(sample().getExpectCnt(), list.get(0).getExpectCnt());
		assertEquals(sample().getActualCnt(), list.get(0).getActualCnt());
		assertEquals(sample().getAhtSec(), list.get(0).getAhtSec());
		assertEquals(sample().getNeedAgentCnt(), list.get(0).getNeedAgentCnt());
		assertEquals(sample().getErrorRate(), list.get(0).getErrorRate());
		assertEquals(sample().getHolidayYn(), list.get(0).getHolidayYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new WsForecastIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new WsForecastIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (WsForecastIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = WsForecastFlow.INIT;
		state = WsForecastFlow.RULE.next("allocate", state);
		state = WsForecastFlow.RULE.next("begin", state);
		state = WsForecastFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		WsForecastFlow.RULE.next("finish", WsForecastFlow.INIT);
	}
}
