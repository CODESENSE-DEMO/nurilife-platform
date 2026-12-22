package kr.co.nurilife.dws.ft.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 설계사실적팩트 : 검증, 산식, 연계파일, 상태 전이 */
public class FtFactAgentRuleTest {

	private static FtFactAgentVO sample() {
		FtFactAgentVO vo = new FtFactAgentVO();
		vo.setFactAgentNo("FFA00002024001");
		vo.setBaseDt("20220516");
		vo.setAgentCd("AG003758");
		vo.setAgentNm("박도윤");
		vo.setOrgKey("DDO00002024001");
		vo.setNewContCnt("428");
		vo.setPremAmt("300000");
		vo.setCommAmt("1000000");
		vo.setPersistRate("9.9");
		vo.setActiveYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), FtFactAgentValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		FtFactAgentVO vo = sample();
		vo.setFactAgentNo("");
		assertEquals(1, FtFactAgentValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		FtFactAgentVO vo = sample();
		vo.setBaseDt("20230230");
		assertFalse(FtFactAgentValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		FtFactAgentIfRecord record = new FtFactAgentIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<FtFactAgentVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(FtFactAgentIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getFactAgentNo(), list.get(0).getFactAgentNo());
		assertEquals(sample().getBaseDt(), list.get(0).getBaseDt());
		assertEquals(sample().getAgentCd(), list.get(0).getAgentCd());
		assertEquals(sample().getAgentNm(), list.get(0).getAgentNm());
		assertEquals(sample().getOrgKey(), list.get(0).getOrgKey());
		assertEquals(sample().getNewContCnt(), list.get(0).getNewContCnt());
		assertEquals(sample().getPremAmt(), list.get(0).getPremAmt());
		assertEquals(sample().getCommAmt(), list.get(0).getCommAmt());
		assertEquals(sample().getPersistRate(), list.get(0).getPersistRate());
		assertEquals(sample().getActiveYn(), list.get(0).getActiveYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new FtFactAgentIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new FtFactAgentIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (FtFactAgentIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = FtFactAgentFlow.INIT;
		state = FtFactAgentFlow.RULE.next("extract", state);
		state = FtFactAgentFlow.RULE.next("cleanse", state);
		state = FtFactAgentFlow.RULE.next("load", state);
		state = FtFactAgentFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		FtFactAgentFlow.RULE.next("verify", FtFactAgentFlow.INIT);
	}
}
