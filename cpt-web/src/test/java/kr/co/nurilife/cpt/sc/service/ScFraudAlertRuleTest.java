package kr.co.nurilife.cpt.sc.service;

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

/** 이상거래탐지 : 검증, 산식, 연계파일, 상태 전이 */
public class ScFraudAlertRuleTest {

	private static ScFraudAlertVO sample() {
		ScFraudAlertVO vo = new ScFraudAlertVO();
		vo.setAlertNo("SFA00002024001");
		vo.setMemberNo("MM000002024001");
		vo.setMemberNm("최지우");
		vo.setDetectDt("20240409");
		vo.setRuleCd("05");
		vo.setRiskScore("23");
		vo.setTranAmt("1000000");
		vo.setAccessIp("10.20.24.127");
		vo.setBlockYn("N");
		vo.setReleaseDt("20240416");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), ScFraudAlertValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		ScFraudAlertVO vo = sample();
		vo.setAlertNo("");
		assertEquals(1, ScFraudAlertValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		ScFraudAlertVO vo = sample();
		vo.setDetectDt("20230230");
		assertFalse(ScFraudAlertValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_detectDt_releaseDt() {
		ScFraudAlertVO vo = sample();
		vo.setDetectDt(DtUtil.addDays(vo.getReleaseDt(), 1));
		assertFalse(ScFraudAlertValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		ScFraudAlertIfRecord record = new ScFraudAlertIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<ScFraudAlertVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(ScFraudAlertIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getAlertNo(), list.get(0).getAlertNo());
		assertEquals(sample().getMemberNo(), list.get(0).getMemberNo());
		assertEquals(sample().getMemberNm(), list.get(0).getMemberNm());
		assertEquals(sample().getDetectDt(), list.get(0).getDetectDt());
		assertEquals(sample().getRuleCd(), list.get(0).getRuleCd());
		assertEquals(sample().getRiskScore(), list.get(0).getRiskScore());
		assertEquals(sample().getTranAmt(), list.get(0).getTranAmt());
		assertEquals(sample().getAccessIp(), list.get(0).getAccessIp());
		assertEquals(sample().getBlockYn(), list.get(0).getBlockYn());
		assertEquals(sample().getReleaseDt(), list.get(0).getReleaseDt());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new ScFraudAlertIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new ScFraudAlertIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (ScFraudAlertIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = ScFraudAlertFlow.INIT;
		state = ScFraudAlertFlow.RULE.next("verify", state);
		state = ScFraudAlertFlow.RULE.next("receive", state);
		state = ScFraudAlertFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		ScFraudAlertFlow.RULE.next("complete", ScFraudAlertFlow.INIT);
	}
}
