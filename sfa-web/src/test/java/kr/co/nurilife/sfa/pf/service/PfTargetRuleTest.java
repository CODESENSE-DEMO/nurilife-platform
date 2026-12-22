package kr.co.nurilife.sfa.pf.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 영업목표 : 검증, 산식, 연계파일, 상태 전이 */
public class PfTargetRuleTest {

	private static PfTargetVO sample() {
		PfTargetVO vo = new PfTargetVO();
		vo.setTargetNo("PT000002024001");
		vo.setTargetYm("202311");
		vo.setOrgCd("OR2295");
		vo.setOrgNm("조직명 1");
		vo.setTargetTypeCd("02");
		vo.setTargetCnt("437");
		vo.setTargetAmt("500000");
		vo.setResultCnt("28");
		vo.setResultAmt("100000");
		vo.setBaseDt("20231124");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), PfTargetValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		PfTargetVO vo = sample();
		vo.setTargetNo("");
		assertEquals(1, PfTargetValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		PfTargetVO vo = sample();
		vo.setBaseDt("20230230");
		assertFalse(PfTargetValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		PfTargetIfRecord record = new PfTargetIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<PfTargetVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(PfTargetIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getTargetNo(), list.get(0).getTargetNo());
		assertEquals(sample().getTargetYm(), list.get(0).getTargetYm());
		assertEquals(sample().getOrgCd(), list.get(0).getOrgCd());
		assertEquals(sample().getOrgNm(), list.get(0).getOrgNm());
		assertEquals(sample().getTargetTypeCd(), list.get(0).getTargetTypeCd());
		assertEquals(sample().getTargetCnt(), list.get(0).getTargetCnt());
		assertEquals(sample().getTargetAmt(), list.get(0).getTargetAmt());
		assertEquals(sample().getResultCnt(), list.get(0).getResultCnt());
		assertEquals(sample().getResultAmt(), list.get(0).getResultAmt());
		assertEquals(sample().getBaseDt(), list.get(0).getBaseDt());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new PfTargetIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new PfTargetIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (PfTargetIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = PfTargetFlow.INIT;
		state = PfTargetFlow.RULE.next("assign", state);
		state = PfTargetFlow.RULE.next("start", state);
		state = PfTargetFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		PfTargetFlow.RULE.next("complete", PfTargetFlow.INIT);
	}
}
