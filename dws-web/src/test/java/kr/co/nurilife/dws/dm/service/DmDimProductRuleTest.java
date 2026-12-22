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

/** 상품차원 : 검증, 산식, 연계파일, 상태 전이 */
public class DmDimProductRuleTest {

	private static DmDimProductVO sample() {
		DmDimProductVO vo = new DmDimProductVO();
		vo.setProdKey("DDP00002024001");
		vo.setProdCd("PR540");
		vo.setProdNm("상품명 1");
		vo.setProdCatCd("05");
		vo.setCoverTypeCd("03");
		vo.setSaleStartDt("20230301");
		vo.setSaleEndDt("20230316");
		vo.setBasePremAmt("2500000");
		vo.setVersionNo("15");
		vo.setSaleYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), DmDimProductValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		DmDimProductVO vo = sample();
		vo.setProdKey("");
		assertEquals(1, DmDimProductValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		DmDimProductVO vo = sample();
		vo.setSaleStartDt("20230230");
		assertFalse(DmDimProductValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_saleStartDt_saleEndDt() {
		DmDimProductVO vo = sample();
		vo.setSaleStartDt(DtUtil.addDays(vo.getSaleEndDt(), 1));
		assertFalse(DmDimProductValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		DmDimProductIfRecord record = new DmDimProductIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<DmDimProductVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(DmDimProductIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getProdKey(), list.get(0).getProdKey());
		assertEquals(sample().getProdCd(), list.get(0).getProdCd());
		assertEquals(sample().getProdNm(), list.get(0).getProdNm());
		assertEquals(sample().getProdCatCd(), list.get(0).getProdCatCd());
		assertEquals(sample().getCoverTypeCd(), list.get(0).getCoverTypeCd());
		assertEquals(sample().getSaleStartDt(), list.get(0).getSaleStartDt());
		assertEquals(sample().getSaleEndDt(), list.get(0).getSaleEndDt());
		assertEquals(sample().getBasePremAmt(), list.get(0).getBasePremAmt());
		assertEquals(sample().getVersionNo(), list.get(0).getVersionNo());
		assertEquals(sample().getSaleYn(), list.get(0).getSaleYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new DmDimProductIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new DmDimProductIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (DmDimProductIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = DmDimProductFlow.INIT;
		state = DmDimProductFlow.RULE.next("extract", state);
		state = DmDimProductFlow.RULE.next("cleanse", state);
		state = DmDimProductFlow.RULE.next("load", state);
		state = DmDimProductFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		DmDimProductFlow.RULE.next("verify", DmDimProductFlow.INIT);
	}
}
