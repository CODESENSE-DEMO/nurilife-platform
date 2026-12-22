package kr.co.nurilife.sfa.ed.service;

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

/** 판매자격 : 검증, 산식, 연계파일, 상태 전이 */
public class EdLicenseRuleTest {

	private static EdLicenseVO sample() {
		EdLicenseVO vo = new EdLicenseVO();
		vo.setLicenseNo("EL000002024001");
		vo.setAgentCd("AG001416");
		vo.setAgentNm("박도윤");
		vo.setLicenseTypeCd("02");
		vo.setAcquireDt("20220103");
		vo.setExpireDt("20220117");
		vo.setIssueOrgNm("발급기관명 1");
		vo.setRenewCnt("27");
		vo.setVariableYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), EdLicenseValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		EdLicenseVO vo = sample();
		vo.setLicenseNo("");
		assertEquals(1, EdLicenseValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		EdLicenseVO vo = sample();
		vo.setAcquireDt("20230230");
		assertFalse(EdLicenseValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_acquireDt_expireDt() {
		EdLicenseVO vo = sample();
		vo.setAcquireDt(DtUtil.addDays(vo.getExpireDt(), 1));
		assertFalse(EdLicenseValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		EdLicenseIfRecord record = new EdLicenseIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<EdLicenseVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(EdLicenseIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getLicenseNo(), list.get(0).getLicenseNo());
		assertEquals(sample().getAgentCd(), list.get(0).getAgentCd());
		assertEquals(sample().getAgentNm(), list.get(0).getAgentNm());
		assertEquals(sample().getLicenseTypeCd(), list.get(0).getLicenseTypeCd());
		assertEquals(sample().getAcquireDt(), list.get(0).getAcquireDt());
		assertEquals(sample().getExpireDt(), list.get(0).getExpireDt());
		assertEquals(sample().getIssueOrgNm(), list.get(0).getIssueOrgNm());
		assertEquals(sample().getRenewCnt(), list.get(0).getRenewCnt());
		assertEquals(sample().getVariableYn(), list.get(0).getVariableYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new EdLicenseIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new EdLicenseIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (EdLicenseIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = EdLicenseFlow.INIT;
		state = EdLicenseFlow.RULE.next("assign", state);
		state = EdLicenseFlow.RULE.next("start", state);
		state = EdLicenseFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		EdLicenseFlow.RULE.next("complete", EdLicenseFlow.INIT);
	}
}
