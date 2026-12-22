package kr.co.nurilife.cpt.sc.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 로그인기록 : 검증, 산식, 연계파일, 상태 전이 */
public class ScLoginLogRuleTest {

	private static ScLoginLogVO sample() {
		ScLoginLogVO vo = new ScLoginLogVO();
		vo.setLoginLogNo("SLL00002024001");
		vo.setMemberNo("MM000002024001");
		vo.setLoginId("user01");
		vo.setMemberNm("최지우");
		vo.setLoginDt("20220813");
		vo.setLoginTm("165420");
		vo.setLoginIp("10.20.21.228");
		vo.setAuthTypeCd("01");
		vo.setFailCnt("150");
		vo.setSuccessYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), ScLoginLogValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		ScLoginLogVO vo = sample();
		vo.setLoginLogNo("");
		assertEquals(1, ScLoginLogValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		ScLoginLogVO vo = sample();
		vo.setLoginDt("20230230");
		assertFalse(ScLoginLogValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		ScLoginLogIfRecord record = new ScLoginLogIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<ScLoginLogVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(ScLoginLogIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getLoginLogNo(), list.get(0).getLoginLogNo());
		assertEquals(sample().getMemberNo(), list.get(0).getMemberNo());
		assertEquals(sample().getLoginId(), list.get(0).getLoginId());
		assertEquals(sample().getMemberNm(), list.get(0).getMemberNm());
		assertEquals(sample().getLoginDt(), list.get(0).getLoginDt());
		assertEquals(sample().getLoginTm(), list.get(0).getLoginTm());
		assertEquals(sample().getLoginIp(), list.get(0).getLoginIp());
		assertEquals(sample().getAuthTypeCd(), list.get(0).getAuthTypeCd());
		assertEquals(sample().getFailCnt(), list.get(0).getFailCnt());
		assertEquals(sample().getSuccessYn(), list.get(0).getSuccessYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new ScLoginLogIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new ScLoginLogIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (ScLoginLogIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = ScLoginLogFlow.INIT;
		state = ScLoginLogFlow.RULE.next("verify", state);
		state = ScLoginLogFlow.RULE.next("receive", state);
		state = ScLoginLogFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		ScLoginLogFlow.RULE.next("complete", ScLoginLogFlow.INIT);
	}
}
