package kr.co.nurilife.cpt.my.service;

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

/** 계약정보변경 : 검증, 산식, 연계파일, 상태 전이 */
public class MyContInfoChgRuleTest {

	private static MyContInfoChgVO sample() {
		MyContInfoChgVO vo = new MyContInfoChgVO();
		vo.setChgReqNo("MCI00002024001");
		vo.setContNo("CO00000599");
		vo.setMemberNo("MM000002024001");
		vo.setContractorNm("김민준");
		vo.setChgItemCd("05");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setReqDt("20220612");
		vo.setApplyDt("20220621");
		vo.setDocNeedYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), MyContInfoChgValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		MyContInfoChgVO vo = sample();
		vo.setChgReqNo("");
		assertEquals(1, MyContInfoChgValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		MyContInfoChgVO vo = sample();
		vo.setReqDt("20230230");
		assertFalse(MyContInfoChgValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_reqDt_applyDt() {
		MyContInfoChgVO vo = sample();
		vo.setReqDt(DtUtil.addDays(vo.getApplyDt(), 1));
		assertFalse(MyContInfoChgValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		MyContInfoChgIfRecord record = new MyContInfoChgIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<MyContInfoChgVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(MyContInfoChgIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getChgReqNo(), list.get(0).getChgReqNo());
		assertEquals(sample().getContNo(), list.get(0).getContNo());
		assertEquals(sample().getMemberNo(), list.get(0).getMemberNo());
		assertEquals(sample().getContractorNm(), list.get(0).getContractorNm());
		assertEquals(sample().getChgItemCd(), list.get(0).getChgItemCd());
		assertEquals(sample().getBefValueCn(), list.get(0).getBefValueCn());
		assertEquals(sample().getAftValueCn(), list.get(0).getAftValueCn());
		assertEquals(sample().getReqDt(), list.get(0).getReqDt());
		assertEquals(sample().getApplyDt(), list.get(0).getApplyDt());
		assertEquals(sample().getDocNeedYn(), list.get(0).getDocNeedYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new MyContInfoChgIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new MyContInfoChgIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (MyContInfoChgIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = MyContInfoChgFlow.INIT;
		state = MyContInfoChgFlow.RULE.next("verify", state);
		state = MyContInfoChgFlow.RULE.next("receive", state);
		state = MyContInfoChgFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		MyContInfoChgFlow.RULE.next("complete", MyContInfoChgFlow.INIT);
	}
}
