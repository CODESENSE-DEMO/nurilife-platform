package kr.co.nurilife.dws.gv.service;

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

/** 데이터권한 : 검증, 산식, 연계파일, 상태 전이 */
public class GvAccessGrantRuleTest {

	private static GvAccessGrantVO sample() {
		GvAccessGrantVO vo = new GvAccessGrantVO();
		vo.setGrantNo("GAG00002024001");
		vo.setUserId("user01");
		vo.setUserNm("박도윤");
		vo.setTableNm("테이블명 1");
		vo.setGrantTypeCd("03");
		vo.setReqDt("20220211");
		vo.setGrantStartDt("20220213");
		vo.setGrantEndDt("20220221");
		vo.setPurposeCn("사용목적 1");
		vo.setRowLimitCnt("307");
		vo.setMaskYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), GvAccessGrantValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		GvAccessGrantVO vo = sample();
		vo.setGrantNo("");
		assertEquals(1, GvAccessGrantValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		GvAccessGrantVO vo = sample();
		vo.setReqDt("20230230");
		assertFalse(GvAccessGrantValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_grantStartDt_grantEndDt() {
		GvAccessGrantVO vo = sample();
		vo.setGrantStartDt(DtUtil.addDays(vo.getGrantEndDt(), 1));
		assertFalse(GvAccessGrantValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_reqDt_grantStartDt() {
		GvAccessGrantVO vo = sample();
		vo.setReqDt(DtUtil.addDays(vo.getGrantStartDt(), 1));
		assertFalse(GvAccessGrantValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		GvAccessGrantIfRecord record = new GvAccessGrantIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<GvAccessGrantVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(GvAccessGrantIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getGrantNo(), list.get(0).getGrantNo());
		assertEquals(sample().getUserId(), list.get(0).getUserId());
		assertEquals(sample().getUserNm(), list.get(0).getUserNm());
		assertEquals(sample().getTableNm(), list.get(0).getTableNm());
		assertEquals(sample().getGrantTypeCd(), list.get(0).getGrantTypeCd());
		assertEquals(sample().getReqDt(), list.get(0).getReqDt());
		assertEquals(sample().getGrantStartDt(), list.get(0).getGrantStartDt());
		assertEquals(sample().getGrantEndDt(), list.get(0).getGrantEndDt());
		assertEquals(sample().getPurposeCn(), list.get(0).getPurposeCn());
		assertEquals(sample().getRowLimitCnt(), list.get(0).getRowLimitCnt());
		assertEquals(sample().getMaskYn(), list.get(0).getMaskYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new GvAccessGrantIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new GvAccessGrantIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (GvAccessGrantIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = GvAccessGrantFlow.INIT;
		state = GvAccessGrantFlow.RULE.next("extract", state);
		state = GvAccessGrantFlow.RULE.next("cleanse", state);
		state = GvAccessGrantFlow.RULE.next("load", state);
		state = GvAccessGrantFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		GvAccessGrantFlow.RULE.next("verify", GvAccessGrantFlow.INIT);
	}
}
