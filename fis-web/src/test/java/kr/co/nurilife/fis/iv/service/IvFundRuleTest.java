package kr.co.nurilife.fis.iv.service;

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

/** 수익증권 : 검증, 산식, 연계파일, 상태 전이 */
public class IvFundRuleTest {

	private static IvFundVO sample() {
		IvFundVO vo = new IvFundVO();
		vo.setFundNo("IF000002024001");
		vo.setFundNm("펀드명 1");
		vo.setMgmtCompNm("운용사명 1");
		vo.setBuyDt("20220108");
		vo.setBuyQty("46");
		vo.setBuyAmt("3000000");
		vo.setBasePrice("913");
		vo.setEvalAmt("41");
		vo.setFundTypeCd("03");
		vo.setHedgeYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), IvFundValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		IvFundVO vo = sample();
		vo.setFundNo("");
		assertEquals(1, IvFundValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		IvFundVO vo = sample();
		vo.setBuyDt("20230230");
		assertFalse(IvFundValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_evalAmt_buyQty() {
		IvFundVO vo = sample();
		vo.setEvalAmt(AmtUtil.toStr(AmtUtil.divide(AmtUtil.toDec(vo.getBuyQty()).multiply(AmtUtil.toDec(vo.getBasePrice())), new BigDecimal("1000"), 0).add(BigDecimal.ONE)));
		assertFalse(IvFundValidator.validate(vo).isEmpty());
	}

	@Test
	public void 산식계산_evalAmt() {
		IvFundVO vo = sample();
		vo.setEvalAmt("0");
		IvFundValidator.calculate(vo);
		assertEquals("41", vo.getEvalAmt());
		assertTrue(IvFundValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		IvFundIfRecord record = new IvFundIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<IvFundVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(IvFundIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getFundNo(), list.get(0).getFundNo());
		assertEquals(sample().getFundNm(), list.get(0).getFundNm());
		assertEquals(sample().getMgmtCompNm(), list.get(0).getMgmtCompNm());
		assertEquals(sample().getBuyDt(), list.get(0).getBuyDt());
		assertEquals(sample().getBuyQty(), list.get(0).getBuyQty());
		assertEquals(sample().getBuyAmt(), list.get(0).getBuyAmt());
		assertEquals(sample().getBasePrice(), list.get(0).getBasePrice());
		assertEquals(sample().getEvalAmt(), list.get(0).getEvalAmt());
		assertEquals(sample().getFundTypeCd(), list.get(0).getFundTypeCd());
		assertEquals(sample().getHedgeYn(), list.get(0).getHedgeYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new IvFundIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new IvFundIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (IvFundIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = IvFundFlow.INIT;
		state = IvFundFlow.RULE.next("requestAprv", state);
		state = IvFundFlow.RULE.next("approve", state);
		state = IvFundFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		IvFundFlow.RULE.next("post", IvFundFlow.INIT);
	}
}
