package kr.co.nurilife.fis.gl.service;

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

import org.junit.Test;

/** 예산 : 검증, 산식, 연계파일, 상태 전이 */
public class GlBudgetRuleTest {

	private static GlBudgetVO sample() {
		GlBudgetVO vo = new GlBudgetVO();
		vo.setBudgetNo("GB000002024001");
		vo.setBudgetYy("2023");
		vo.setDeptCd("DE00007799");
		vo.setAcctCd("GA000001");
		vo.setBudgetNm("예산명 1");
		vo.setOrgBudgetAmt("500000");
		vo.setAddBudgetAmt("3000000");
		vo.setUsedAmt("3000000");
		vo.setCtrlTypeCd("03");
		vo.setApplyDt("20230803");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), GlBudgetValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		GlBudgetVO vo = sample();
		vo.setBudgetNo("");
		assertEquals(1, GlBudgetValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		GlBudgetVO vo = sample();
		vo.setApplyDt("20230230");
		assertFalse(GlBudgetValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_usedAmt_orgBudgetAmt() {
		GlBudgetVO vo = sample();
		vo.setUsedAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getOrgBudgetAmt()).add(AmtUtil.toDec(vo.getAddBudgetAmt())).add(BigDecimal.ONE)));
		assertFalse(GlBudgetValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		GlBudgetIfRecord record = new GlBudgetIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<GlBudgetVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(GlBudgetIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getBudgetNo(), list.get(0).getBudgetNo());
		assertEquals(sample().getBudgetYy(), list.get(0).getBudgetYy());
		assertEquals(sample().getDeptCd(), list.get(0).getDeptCd());
		assertEquals(sample().getAcctCd(), list.get(0).getAcctCd());
		assertEquals(sample().getBudgetNm(), list.get(0).getBudgetNm());
		assertEquals(sample().getOrgBudgetAmt(), list.get(0).getOrgBudgetAmt());
		assertEquals(sample().getAddBudgetAmt(), list.get(0).getAddBudgetAmt());
		assertEquals(sample().getUsedAmt(), list.get(0).getUsedAmt());
		assertEquals(sample().getCtrlTypeCd(), list.get(0).getCtrlTypeCd());
		assertEquals(sample().getApplyDt(), list.get(0).getApplyDt());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new GlBudgetIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new GlBudgetIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (GlBudgetIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = GlBudgetFlow.INIT;
		state = GlBudgetFlow.RULE.next("requestAprv", state);
		state = GlBudgetFlow.RULE.next("approve", state);
		state = GlBudgetFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		GlBudgetFlow.RULE.next("post", GlBudgetFlow.INIT);
	}
}
