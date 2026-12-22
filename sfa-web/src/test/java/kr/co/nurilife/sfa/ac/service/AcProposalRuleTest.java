package kr.co.nurilife.sfa.ac.service;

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

/** 가입설계 : 검증, 산식, 연계파일, 상태 전이 */
public class AcProposalRuleTest {

	private static AcProposalVO sample() {
		AcProposalVO vo = new AcProposalVO();
		vo.setProposalNo("AP000002024001");
		vo.setAgentCd("AG008856");
		vo.setCustNo("CU00007517");
		vo.setCustNm("이서연");
		vo.setProdCd("PR672");
		vo.setProposalDt("20221203");
		vo.setValidEndDt("20221215");
		vo.setSumAssuredAmt("2500000");
		vo.setPremiumAmt("500000");
		vo.setPayCycleCd("01");
		vo.setSignYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), AcProposalValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		AcProposalVO vo = sample();
		vo.setProposalNo("");
		assertEquals(1, AcProposalValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		AcProposalVO vo = sample();
		vo.setProposalDt("20230230");
		assertFalse(AcProposalValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_proposalDt_validEndDt() {
		AcProposalVO vo = sample();
		vo.setProposalDt(DtUtil.addDays(vo.getValidEndDt(), 1));
		assertFalse(AcProposalValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		AcProposalIfRecord record = new AcProposalIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<AcProposalVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(AcProposalIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getProposalNo(), list.get(0).getProposalNo());
		assertEquals(sample().getAgentCd(), list.get(0).getAgentCd());
		assertEquals(sample().getCustNo(), list.get(0).getCustNo());
		assertEquals(sample().getCustNm(), list.get(0).getCustNm());
		assertEquals(sample().getProdCd(), list.get(0).getProdCd());
		assertEquals(sample().getProposalDt(), list.get(0).getProposalDt());
		assertEquals(sample().getValidEndDt(), list.get(0).getValidEndDt());
		assertEquals(sample().getSumAssuredAmt(), list.get(0).getSumAssuredAmt());
		assertEquals(sample().getPremiumAmt(), list.get(0).getPremiumAmt());
		assertEquals(sample().getPayCycleCd(), list.get(0).getPayCycleCd());
		assertEquals(sample().getSignYn(), list.get(0).getSignYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new AcProposalIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new AcProposalIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (AcProposalIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = AcProposalFlow.INIT;
		state = AcProposalFlow.RULE.next("assign", state);
		state = AcProposalFlow.RULE.next("start", state);
		state = AcProposalFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		AcProposalFlow.RULE.next("complete", AcProposalFlow.INIT);
	}
}
