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

/** 조직차원 : 검증, 산식, 연계파일, 상태 전이 */
public class DmDimOrgRuleTest {

	private static DmDimOrgVO sample() {
		DmDimOrgVO vo = new DmDimOrgVO();
		vo.setOrgKey("DDO00002024001");
		vo.setOrgCd("OR2917");
		vo.setOrgNm("조직명 1");
		vo.setUpperOrgCd("UP5201");
		vo.setOrgLevel("1");
		vo.setOrgTypeCd("04");
		vo.setValidStartDt("20240102");
		vo.setValidEndDt("20240114");
		vo.setHeadCnt("383");
		vo.setCloseYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), DmDimOrgValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		DmDimOrgVO vo = sample();
		vo.setOrgKey("");
		assertEquals(1, DmDimOrgValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		DmDimOrgVO vo = sample();
		vo.setValidStartDt("20230230");
		assertFalse(DmDimOrgValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_validStartDt_validEndDt() {
		DmDimOrgVO vo = sample();
		vo.setValidStartDt(DtUtil.addDays(vo.getValidEndDt(), 1));
		assertFalse(DmDimOrgValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		DmDimOrgIfRecord record = new DmDimOrgIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<DmDimOrgVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(DmDimOrgIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getOrgKey(), list.get(0).getOrgKey());
		assertEquals(sample().getOrgCd(), list.get(0).getOrgCd());
		assertEquals(sample().getOrgNm(), list.get(0).getOrgNm());
		assertEquals(sample().getUpperOrgCd(), list.get(0).getUpperOrgCd());
		assertEquals(sample().getOrgLevel(), list.get(0).getOrgLevel());
		assertEquals(sample().getOrgTypeCd(), list.get(0).getOrgTypeCd());
		assertEquals(sample().getValidStartDt(), list.get(0).getValidStartDt());
		assertEquals(sample().getValidEndDt(), list.get(0).getValidEndDt());
		assertEquals(sample().getHeadCnt(), list.get(0).getHeadCnt());
		assertEquals(sample().getCloseYn(), list.get(0).getCloseYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new DmDimOrgIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new DmDimOrgIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (DmDimOrgIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = DmDimOrgFlow.INIT;
		state = DmDimOrgFlow.RULE.next("extract", state);
		state = DmDimOrgFlow.RULE.next("cleanse", state);
		state = DmDimOrgFlow.RULE.next("load", state);
		state = DmDimOrgFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		DmDimOrgFlow.RULE.next("verify", DmDimOrgFlow.INIT);
	}
}
