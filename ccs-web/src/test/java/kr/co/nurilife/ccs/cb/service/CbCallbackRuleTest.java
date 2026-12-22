package kr.co.nurilife.ccs.cb.service;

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

/** 콜백 : 검증, 산식, 연계파일, 상태 전이 */
public class CbCallbackRuleTest {

	private static CbCallbackVO sample() {
		CbCallbackVO vo = new CbCallbackVO();
		vo.setCallbackNo("CC000002024001");
		vo.setReqDt("20230713");
		vo.setReqTm("1326");
		vo.setCustNm("박도윤");
		vo.setTelNo("010-8431-3001");
		vo.setHopeDt("20230718");
		vo.setHopeTm("0955");
		vo.setReasonCd("01");
		vo.setTryCnt("37");
		vo.setAgentId("user01");
		vo.setPriorityCd("4");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), CbCallbackValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		CbCallbackVO vo = sample();
		vo.setCallbackNo("");
		assertEquals(1, CbCallbackValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		CbCallbackVO vo = sample();
		vo.setReqDt("20230230");
		assertFalse(CbCallbackValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_reqDt_hopeDt() {
		CbCallbackVO vo = sample();
		vo.setReqDt(DtUtil.addDays(vo.getHopeDt(), 1));
		assertFalse(CbCallbackValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		CbCallbackIfRecord record = new CbCallbackIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<CbCallbackVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(CbCallbackIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getCallbackNo(), list.get(0).getCallbackNo());
		assertEquals(sample().getReqDt(), list.get(0).getReqDt());
		assertEquals(sample().getReqTm(), list.get(0).getReqTm());
		assertEquals(sample().getCustNm(), list.get(0).getCustNm());
		assertEquals(sample().getTelNo(), list.get(0).getTelNo());
		assertEquals(sample().getHopeDt(), list.get(0).getHopeDt());
		assertEquals(sample().getHopeTm(), list.get(0).getHopeTm());
		assertEquals(sample().getReasonCd(), list.get(0).getReasonCd());
		assertEquals(sample().getTryCnt(), list.get(0).getTryCnt());
		assertEquals(sample().getAgentId(), list.get(0).getAgentId());
		assertEquals(sample().getPriorityCd(), list.get(0).getPriorityCd());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new CbCallbackIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new CbCallbackIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (CbCallbackIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = CbCallbackFlow.INIT;
		state = CbCallbackFlow.RULE.next("allocate", state);
		state = CbCallbackFlow.RULE.next("begin", state);
		state = CbCallbackFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		CbCallbackFlow.RULE.next("finish", CbCallbackFlow.INIT);
	}
}
