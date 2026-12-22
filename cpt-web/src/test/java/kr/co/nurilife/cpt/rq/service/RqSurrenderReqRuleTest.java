package kr.co.nurilife.cpt.rq.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;

import org.junit.Test;

/** 해약신청 : 검증, 산식, 연계파일, 상태 전이 */
public class RqSurrenderReqRuleTest {

	private static RqSurrenderReqVO sample() {
		RqSurrenderReqVO vo = new RqSurrenderReqVO();
		vo.setSurrReqNo("RSR00002024001");
		vo.setContNo("CO00002891");
		vo.setMemberNm("최지우");
		vo.setReqDt("20220603");
		vo.setSurrTypeCd("01");
		vo.setReasonCd("04");
		vo.setSurrenderAmt("3000000");
		vo.setTaxAmt("500000");
		vo.setPayDueDt("20220617");
		vo.setRetentionYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), RqSurrenderReqValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		RqSurrenderReqVO vo = sample();
		vo.setSurrReqNo("");
		assertEquals(1, RqSurrenderReqValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		RqSurrenderReqVO vo = sample();
		vo.setReqDt("20230230");
		assertFalse(RqSurrenderReqValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_taxAmt_surrenderAmt() {
		RqSurrenderReqVO vo = sample();
		vo.setTaxAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getSurrenderAmt()).add(BigDecimal.ONE)));
		assertFalse(RqSurrenderReqValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_reqDt_payDueDt() {
		RqSurrenderReqVO vo = sample();
		vo.setReqDt(DtUtil.addDays(vo.getPayDueDt(), 1));
		assertFalse(RqSurrenderReqValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		RqSurrenderReqIfRecord record = new RqSurrenderReqIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<RqSurrenderReqVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(RqSurrenderReqIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getSurrReqNo(), list.get(0).getSurrReqNo());
		assertEquals(sample().getContNo(), list.get(0).getContNo());
		assertEquals(sample().getMemberNm(), list.get(0).getMemberNm());
		assertEquals(sample().getReqDt(), list.get(0).getReqDt());
		assertEquals(sample().getSurrTypeCd(), list.get(0).getSurrTypeCd());
		assertEquals(sample().getReasonCd(), list.get(0).getReasonCd());
		assertEquals(sample().getSurrenderAmt(), list.get(0).getSurrenderAmt());
		assertEquals(sample().getTaxAmt(), list.get(0).getTaxAmt());
		assertEquals(sample().getPayDueDt(), list.get(0).getPayDueDt());
		assertEquals(sample().getRetentionYn(), list.get(0).getRetentionYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new RqSurrenderReqIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new RqSurrenderReqIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (RqSurrenderReqIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = RqSurrenderReqFlow.INIT;
		state = RqSurrenderReqFlow.RULE.next("verify", state);
		state = RqSurrenderReqFlow.RULE.next("receive", state);
		state = RqSurrenderReqFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		RqSurrenderReqFlow.RULE.next("complete", RqSurrenderReqFlow.INIT);
	}
}
