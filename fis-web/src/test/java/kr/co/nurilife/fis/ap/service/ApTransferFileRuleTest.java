package kr.co.nurilife.fis.ap.service;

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

/** 이체파일 : 검증, 산식, 연계파일, 상태 전이 */
public class ApTransferFileRuleTest {

	private static ApTransferFileVO sample() {
		ApTransferFileVO vo = new ApTransferFileVO();
		vo.setTransferNo("ATF00002024001");
		vo.setTransferDt("20220310");
		vo.setBankCd("359");
		vo.setFileNm("파일명 1");
		vo.setTotCnt("628");
		vo.setTotAmt("1000000");
		vo.setNormCnt("185");
		vo.setNormAmt("500000");
		vo.setErrCnt("443");
		vo.setSendYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), ApTransferFileValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		ApTransferFileVO vo = sample();
		vo.setTransferNo("");
		assertEquals(1, ApTransferFileValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		ApTransferFileVO vo = sample();
		vo.setTransferDt("20230230");
		assertFalse(ApTransferFileValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_totCnt_normCnt() {
		ApTransferFileVO vo = sample();
		vo.setTotCnt(AmtUtil.toStr(AmtUtil.toDec(vo.getNormCnt()).add(AmtUtil.toDec(vo.getErrCnt())).add(BigDecimal.ONE)));
		assertFalse(ApTransferFileValidator.validate(vo).isEmpty());
	}

	@Test
	public void 산식계산_totCnt() {
		ApTransferFileVO vo = sample();
		vo.setTotCnt("0");
		ApTransferFileValidator.calculate(vo);
		assertEquals("628", vo.getTotCnt());
		assertTrue(ApTransferFileValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_normAmt_totAmt() {
		ApTransferFileVO vo = sample();
		vo.setNormAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getTotAmt()).add(BigDecimal.ONE)));
		assertFalse(ApTransferFileValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		ApTransferFileIfRecord record = new ApTransferFileIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<ApTransferFileVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(ApTransferFileIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getTransferNo(), list.get(0).getTransferNo());
		assertEquals(sample().getTransferDt(), list.get(0).getTransferDt());
		assertEquals(sample().getBankCd(), list.get(0).getBankCd());
		assertEquals(sample().getFileNm(), list.get(0).getFileNm());
		assertEquals(sample().getTotCnt(), list.get(0).getTotCnt());
		assertEquals(sample().getTotAmt(), list.get(0).getTotAmt());
		assertEquals(sample().getNormCnt(), list.get(0).getNormCnt());
		assertEquals(sample().getNormAmt(), list.get(0).getNormAmt());
		assertEquals(sample().getErrCnt(), list.get(0).getErrCnt());
		assertEquals(sample().getSendYn(), list.get(0).getSendYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new ApTransferFileIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new ApTransferFileIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (ApTransferFileIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = ApTransferFileFlow.INIT;
		state = ApTransferFileFlow.RULE.next("requestAprv", state);
		state = ApTransferFileFlow.RULE.next("approve", state);
		state = ApTransferFileFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		ApTransferFileFlow.RULE.next("post", ApTransferFileFlow.INIT);
	}
}
