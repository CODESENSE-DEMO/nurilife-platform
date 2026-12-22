package kr.co.nurilife.dws.gv.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 컬럼메타 : 검증, 산식, 연계파일, 상태 전이 */
public class GvMetaColumnRuleTest {

	private static GvMetaColumnVO sample() {
		GvMetaColumnVO vo = new GvMetaColumnVO();
		vo.setMetaNo("GMC00002024001");
		vo.setTableNm("테이블명 1");
		vo.setColumnNm("컬럼명 1");
		vo.setColumnKorNm("컬럼한글명 1");
		vo.setDataTypeCd("05");
		vo.setDataLen("5");
		vo.setRegistDt("20231227");
		vo.setPersonalYn("N");
		vo.setEncryptYn("Y");
		vo.setDomainNm("도메인명 1");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), GvMetaColumnValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		GvMetaColumnVO vo = sample();
		vo.setMetaNo("");
		assertEquals(1, GvMetaColumnValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		GvMetaColumnVO vo = sample();
		vo.setRegistDt("20230230");
		assertFalse(GvMetaColumnValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		GvMetaColumnIfRecord record = new GvMetaColumnIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<GvMetaColumnVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(GvMetaColumnIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getMetaNo(), list.get(0).getMetaNo());
		assertEquals(sample().getTableNm(), list.get(0).getTableNm());
		assertEquals(sample().getColumnNm(), list.get(0).getColumnNm());
		assertEquals(sample().getColumnKorNm(), list.get(0).getColumnKorNm());
		assertEquals(sample().getDataTypeCd(), list.get(0).getDataTypeCd());
		assertEquals(sample().getDataLen(), list.get(0).getDataLen());
		assertEquals(sample().getRegistDt(), list.get(0).getRegistDt());
		assertEquals(sample().getPersonalYn(), list.get(0).getPersonalYn());
		assertEquals(sample().getEncryptYn(), list.get(0).getEncryptYn());
		assertEquals(sample().getDomainNm(), list.get(0).getDomainNm());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new GvMetaColumnIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new GvMetaColumnIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (GvMetaColumnIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = GvMetaColumnFlow.INIT;
		state = GvMetaColumnFlow.RULE.next("extract", state);
		state = GvMetaColumnFlow.RULE.next("cleanse", state);
		state = GvMetaColumnFlow.RULE.next("load", state);
		state = GvMetaColumnFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		GvMetaColumnFlow.RULE.next("verify", GvMetaColumnFlow.INIT);
	}
}
