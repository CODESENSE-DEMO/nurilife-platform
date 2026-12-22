package kr.co.nurilife.fis.gl.service;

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

/** 계정과목 : 검증, 산식, 연계파일, 상태 전이 */
public class GlAccountRuleTest {

	private static GlAccountVO sample() {
		GlAccountVO vo = new GlAccountVO();
		vo.setAcctCd("GA000001");
		vo.setAcctNm("계정명 1");
		vo.setUpperAcctCd("UP003319");
		vo.setAcctTypeCd("03");
		vo.setDrCrCd("3");
		vo.setMgmtItemYn("Y");
		vo.setBudgetCtrlYn("Y");
		vo.setUseStartDt("20220923");
		vo.setUseEndDt("20220928");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), GlAccountValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		GlAccountVO vo = sample();
		vo.setAcctCd("");
		assertEquals(1, GlAccountValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		GlAccountVO vo = sample();
		vo.setUseStartDt("20230230");
		assertFalse(GlAccountValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_useStartDt_useEndDt() {
		GlAccountVO vo = sample();
		vo.setUseStartDt(DtUtil.addDays(vo.getUseEndDt(), 1));
		assertFalse(GlAccountValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		GlAccountIfRecord record = new GlAccountIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<GlAccountVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(GlAccountIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getAcctCd(), list.get(0).getAcctCd());
		assertEquals(sample().getAcctNm(), list.get(0).getAcctNm());
		assertEquals(sample().getUpperAcctCd(), list.get(0).getUpperAcctCd());
		assertEquals(sample().getAcctTypeCd(), list.get(0).getAcctTypeCd());
		assertEquals(sample().getDrCrCd(), list.get(0).getDrCrCd());
		assertEquals(sample().getMgmtItemYn(), list.get(0).getMgmtItemYn());
		assertEquals(sample().getBudgetCtrlYn(), list.get(0).getBudgetCtrlYn());
		assertEquals(sample().getUseStartDt(), list.get(0).getUseStartDt());
		assertEquals(sample().getUseEndDt(), list.get(0).getUseEndDt());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new GlAccountIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new GlAccountIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (GlAccountIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = GlAccountFlow.INIT;
		state = GlAccountFlow.RULE.next("requestAprv", state);
		state = GlAccountFlow.RULE.next("approve", state);
		state = GlAccountFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		GlAccountFlow.RULE.next("post", GlAccountFlow.INIT);
	}
}
