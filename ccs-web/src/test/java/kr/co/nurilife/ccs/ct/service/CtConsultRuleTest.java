package kr.co.nurilife.ccs.ct.service;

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

/** 상담이력 : 검증, 산식, 연계파일, 상태 전이 */
public class CtConsultRuleTest {

	private static CtConsultVO sample() {
		CtConsultVO vo = new CtConsultVO();
		vo.setConsultNo("CC000002024001");
		vo.setConsultDt("20221201");
		vo.setCustNo("CU00004540");
		vo.setCustNm("김민준");
		vo.setContNo("CO00006616");
		vo.setConsultTypeCd("04");
		vo.setConsultCn("상담내용 1");
		vo.setAgentId("user01");
		vo.setReContactDt("20221209");
		vo.setAuthYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), CtConsultValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		CtConsultVO vo = sample();
		vo.setConsultNo("");
		assertEquals(1, CtConsultValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		CtConsultVO vo = sample();
		vo.setConsultDt("20230230");
		assertFalse(CtConsultValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_consultDt_reContactDt() {
		CtConsultVO vo = sample();
		vo.setConsultDt(DtUtil.addDays(vo.getReContactDt(), 1));
		assertFalse(CtConsultValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		CtConsultIfRecord record = new CtConsultIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<CtConsultVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(CtConsultIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getConsultNo(), list.get(0).getConsultNo());
		assertEquals(sample().getConsultDt(), list.get(0).getConsultDt());
		assertEquals(sample().getCustNo(), list.get(0).getCustNo());
		assertEquals(sample().getCustNm(), list.get(0).getCustNm());
		assertEquals(sample().getContNo(), list.get(0).getContNo());
		assertEquals(sample().getConsultTypeCd(), list.get(0).getConsultTypeCd());
		assertEquals(sample().getConsultCn(), list.get(0).getConsultCn());
		assertEquals(sample().getAgentId(), list.get(0).getAgentId());
		assertEquals(sample().getReContactDt(), list.get(0).getReContactDt());
		assertEquals(sample().getAuthYn(), list.get(0).getAuthYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new CtConsultIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new CtConsultIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (CtConsultIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = CtConsultFlow.INIT;
		state = CtConsultFlow.RULE.next("allocate", state);
		state = CtConsultFlow.RULE.next("begin", state);
		state = CtConsultFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		CtConsultFlow.RULE.next("finish", CtConsultFlow.INIT);
	}
}
