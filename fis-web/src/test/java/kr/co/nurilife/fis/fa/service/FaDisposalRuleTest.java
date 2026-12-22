package kr.co.nurilife.fis.fa.service;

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

/** 자산처분 : 검증, 산식, 연계파일, 상태 전이 */
public class FaDisposalRuleTest {

	private static FaDisposalVO sample() {
		FaDisposalVO vo = new FaDisposalVO();
		vo.setDisposalNo("FD000002024001");
		vo.setAssetNo("FA000002024001");
		vo.setDisposalDt("20240512");
		vo.setDisposalTypeCd("01");
		vo.setBookAmt("2500000");
		vo.setSaleAmt("2500000");
		vo.setGainLossAmt("0");
		vo.setBuyerNm("매수자명 1");
		vo.setTaxInvoiceYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), FaDisposalValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		FaDisposalVO vo = sample();
		vo.setDisposalNo("");
		assertEquals(1, FaDisposalValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		FaDisposalVO vo = sample();
		vo.setDisposalDt("20230230");
		assertFalse(FaDisposalValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_gainLossAmt_saleAmt() {
		FaDisposalVO vo = sample();
		vo.setGainLossAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getSaleAmt()).subtract(AmtUtil.toDec(vo.getBookAmt())).add(BigDecimal.ONE)));
		assertFalse(FaDisposalValidator.validate(vo).isEmpty());
	}

	@Test
	public void 산식계산_gainLossAmt() {
		FaDisposalVO vo = sample();
		vo.setGainLossAmt("0");
		FaDisposalValidator.calculate(vo);
		assertEquals("0", vo.getGainLossAmt());
		assertTrue(FaDisposalValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		FaDisposalIfRecord record = new FaDisposalIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<FaDisposalVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(FaDisposalIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getDisposalNo(), list.get(0).getDisposalNo());
		assertEquals(sample().getAssetNo(), list.get(0).getAssetNo());
		assertEquals(sample().getDisposalDt(), list.get(0).getDisposalDt());
		assertEquals(sample().getDisposalTypeCd(), list.get(0).getDisposalTypeCd());
		assertEquals(sample().getBookAmt(), list.get(0).getBookAmt());
		assertEquals(sample().getSaleAmt(), list.get(0).getSaleAmt());
		assertEquals(sample().getGainLossAmt(), list.get(0).getGainLossAmt());
		assertEquals(sample().getBuyerNm(), list.get(0).getBuyerNm());
		assertEquals(sample().getTaxInvoiceYn(), list.get(0).getTaxInvoiceYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new FaDisposalIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new FaDisposalIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (FaDisposalIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = FaDisposalFlow.INIT;
		state = FaDisposalFlow.RULE.next("requestAprv", state);
		state = FaDisposalFlow.RULE.next("approve", state);
		state = FaDisposalFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		FaDisposalFlow.RULE.next("post", FaDisposalFlow.INIT);
	}
}
