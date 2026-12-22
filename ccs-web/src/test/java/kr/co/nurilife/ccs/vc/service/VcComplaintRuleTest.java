package kr.co.nurilife.ccs.vc.service;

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

/** 민원 : 검증, 산식, 연계파일, 상태 전이 */
public class VcComplaintRuleTest {

	private static VcComplaintVO sample() {
		VcComplaintVO vo = new VcComplaintVO();
		vo.setComplaintNo("VC000002024001");
		vo.setReceiveDt("20221015");
		vo.setComplainerNm("최지우");
		vo.setTelNo("010-6215-8765");
		vo.setComplaintTypeCd("04");
		vo.setChannelCd("02");
		vo.setContNo("CO00002869");
		vo.setDueDt("20221016");
		vo.setClaimAmt("3000000");
		vo.setComplaintNm("민원제목 1");
		vo.setFssYn("N");
		vo.setRepeatYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), VcComplaintValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		VcComplaintVO vo = sample();
		vo.setComplaintNo("");
		assertEquals(1, VcComplaintValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		VcComplaintVO vo = sample();
		vo.setReceiveDt("20230230");
		assertFalse(VcComplaintValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_receiveDt_dueDt() {
		VcComplaintVO vo = sample();
		vo.setReceiveDt(DtUtil.addDays(vo.getDueDt(), 1));
		assertFalse(VcComplaintValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		VcComplaintIfRecord record = new VcComplaintIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<VcComplaintVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(VcComplaintIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getComplaintNo(), list.get(0).getComplaintNo());
		assertEquals(sample().getReceiveDt(), list.get(0).getReceiveDt());
		assertEquals(sample().getComplainerNm(), list.get(0).getComplainerNm());
		assertEquals(sample().getTelNo(), list.get(0).getTelNo());
		assertEquals(sample().getComplaintTypeCd(), list.get(0).getComplaintTypeCd());
		assertEquals(sample().getChannelCd(), list.get(0).getChannelCd());
		assertEquals(sample().getContNo(), list.get(0).getContNo());
		assertEquals(sample().getDueDt(), list.get(0).getDueDt());
		assertEquals(sample().getClaimAmt(), list.get(0).getClaimAmt());
		assertEquals(sample().getComplaintNm(), list.get(0).getComplaintNm());
		assertEquals(sample().getFssYn(), list.get(0).getFssYn());
		assertEquals(sample().getRepeatYn(), list.get(0).getRepeatYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new VcComplaintIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new VcComplaintIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (VcComplaintIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = VcComplaintFlow.INIT;
		state = VcComplaintFlow.RULE.next("allocate", state);
		state = VcComplaintFlow.RULE.next("begin", state);
		state = VcComplaintFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		VcComplaintFlow.RULE.next("finish", VcComplaintFlow.INIT);
	}
}
