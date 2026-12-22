package kr.co.nurilife.cpt.rq.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 상담예약 : 검증, 산식, 연계파일, 상태 전이 */
public class RqReservationRuleTest {

	private static RqReservationVO sample() {
		RqReservationVO vo = new RqReservationVO();
		vo.setReserveNo("RR000002024001");
		vo.setMemberNo("MM000002024001");
		vo.setMemberNm("이서연");
		vo.setBranchCd("BR1973");
		vo.setReserveDt("20230503");
		vo.setReserveTm("1351");
		vo.setConsultTypeCd("02");
		vo.setTelNo("010-5372-4228");
		vo.setVisitYn("Y");
		vo.setNoShowCnt("467");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), RqReservationValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		RqReservationVO vo = sample();
		vo.setReserveNo("");
		assertEquals(1, RqReservationValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		RqReservationVO vo = sample();
		vo.setReserveDt("20230230");
		assertFalse(RqReservationValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		RqReservationIfRecord record = new RqReservationIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<RqReservationVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(RqReservationIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getReserveNo(), list.get(0).getReserveNo());
		assertEquals(sample().getMemberNo(), list.get(0).getMemberNo());
		assertEquals(sample().getMemberNm(), list.get(0).getMemberNm());
		assertEquals(sample().getBranchCd(), list.get(0).getBranchCd());
		assertEquals(sample().getReserveDt(), list.get(0).getReserveDt());
		assertEquals(sample().getReserveTm(), list.get(0).getReserveTm());
		assertEquals(sample().getConsultTypeCd(), list.get(0).getConsultTypeCd());
		assertEquals(sample().getTelNo(), list.get(0).getTelNo());
		assertEquals(sample().getVisitYn(), list.get(0).getVisitYn());
		assertEquals(sample().getNoShowCnt(), list.get(0).getNoShowCnt());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new RqReservationIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new RqReservationIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (RqReservationIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = RqReservationFlow.INIT;
		state = RqReservationFlow.RULE.next("verify", state);
		state = RqReservationFlow.RULE.next("receive", state);
		state = RqReservationFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		RqReservationFlow.RULE.next("complete", RqReservationFlow.INIT);
	}
}
