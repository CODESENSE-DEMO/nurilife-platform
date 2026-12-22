package kr.co.nurilife.dws.dm.service;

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

/** 고객차원 : 검증, 산식, 연계파일, 상태 전이 */
public class DmDimCustomerRuleTest {

	private static DmDimCustomerVO sample() {
		DmDimCustomerVO vo = new DmDimCustomerVO();
		vo.setCustKey("DDC00002024001");
		vo.setCustNo("CU00000275");
		vo.setCustNm("최지우");
		vo.setAgeGrpCd("02");
		vo.setSexCd("1");
		vo.setRegionCd("05");
		vo.setCustGradeCd("05");
		vo.setIncomeAmt("500000");
		vo.setValidStartDt("20220708");
		vo.setValidEndDt("20220716");
		vo.setCurrentYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), DmDimCustomerValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		DmDimCustomerVO vo = sample();
		vo.setCustKey("");
		assertEquals(1, DmDimCustomerValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		DmDimCustomerVO vo = sample();
		vo.setValidStartDt("20230230");
		assertFalse(DmDimCustomerValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_validStartDt_validEndDt() {
		DmDimCustomerVO vo = sample();
		vo.setValidStartDt(DtUtil.addDays(vo.getValidEndDt(), 1));
		assertFalse(DmDimCustomerValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		DmDimCustomerIfRecord record = new DmDimCustomerIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<DmDimCustomerVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(DmDimCustomerIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getCustKey(), list.get(0).getCustKey());
		assertEquals(sample().getCustNo(), list.get(0).getCustNo());
		assertEquals(sample().getCustNm(), list.get(0).getCustNm());
		assertEquals(sample().getAgeGrpCd(), list.get(0).getAgeGrpCd());
		assertEquals(sample().getSexCd(), list.get(0).getSexCd());
		assertEquals(sample().getRegionCd(), list.get(0).getRegionCd());
		assertEquals(sample().getCustGradeCd(), list.get(0).getCustGradeCd());
		assertEquals(sample().getIncomeAmt(), list.get(0).getIncomeAmt());
		assertEquals(sample().getValidStartDt(), list.get(0).getValidStartDt());
		assertEquals(sample().getValidEndDt(), list.get(0).getValidEndDt());
		assertEquals(sample().getCurrentYn(), list.get(0).getCurrentYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new DmDimCustomerIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new DmDimCustomerIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (DmDimCustomerIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = DmDimCustomerFlow.INIT;
		state = DmDimCustomerFlow.RULE.next("extract", state);
		state = DmDimCustomerFlow.RULE.next("cleanse", state);
		state = DmDimCustomerFlow.RULE.next("load", state);
		state = DmDimCustomerFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		DmDimCustomerFlow.RULE.next("verify", DmDimCustomerFlow.INIT);
	}
}
