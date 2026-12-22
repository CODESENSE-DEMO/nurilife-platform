package kr.co.nurilife.fis.rs.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 책임준비금 : 검증, 산식, 연계파일, 상태 전이 */
public class RsReserveRuleTest {

	private static RsReserveVO sample() {
		RsReserveVO vo = new RsReserveVO();
		vo.setReserveNo("RR000002024001");
		vo.setBaseDt("20220728");
		vo.setProdCatCd("03");
		vo.setReserveTypeCd("03");
		vo.setContCnt("73");
		vo.setNetPremAmt("300000");
		vo.setReserveAmt("1000000");
		vo.setBefReserveAmt("1000000");
		vo.setIntRate("15.3");
		vo.setVerifyYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), RsReserveValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		RsReserveVO vo = sample();
		vo.setReserveNo("");
		assertEquals(1, RsReserveValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		RsReserveVO vo = sample();
		vo.setBaseDt("20230230");
		assertFalse(RsReserveValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		RsReserveIfRecord record = new RsReserveIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<RsReserveVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(RsReserveIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getReserveNo(), list.get(0).getReserveNo());
		assertEquals(sample().getBaseDt(), list.get(0).getBaseDt());
		assertEquals(sample().getProdCatCd(), list.get(0).getProdCatCd());
		assertEquals(sample().getReserveTypeCd(), list.get(0).getReserveTypeCd());
		assertEquals(sample().getContCnt(), list.get(0).getContCnt());
		assertEquals(sample().getNetPremAmt(), list.get(0).getNetPremAmt());
		assertEquals(sample().getReserveAmt(), list.get(0).getReserveAmt());
		assertEquals(sample().getBefReserveAmt(), list.get(0).getBefReserveAmt());
		assertEquals(sample().getIntRate(), list.get(0).getIntRate());
		assertEquals(sample().getVerifyYn(), list.get(0).getVerifyYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new RsReserveIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new RsReserveIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (RsReserveIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = RsReserveFlow.INIT;
		state = RsReserveFlow.RULE.next("requestAprv", state);
		state = RsReserveFlow.RULE.next("approve", state);
		state = RsReserveFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		RsReserveFlow.RULE.next("post", RsReserveFlow.INIT);
	}
}
