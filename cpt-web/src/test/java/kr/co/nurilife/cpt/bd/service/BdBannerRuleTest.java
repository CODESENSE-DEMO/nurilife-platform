package kr.co.nurilife.cpt.bd.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;

import org.junit.Test;

/** 배너 : 검증, 산식, 연계파일, 상태 전이 */
public class BdBannerRuleTest {

	private static BdBannerVO sample() {
		BdBannerVO vo = new BdBannerVO();
		vo.setBannerNo("BB000002024001");
		vo.setBannerNm("배너명 1");
		vo.setPositionCd("01");
		vo.setImgFileNm("이미지파일명 1");
		vo.setLinkUrl("/bd/view.do?no=1");
		vo.setStartDt("20230103");
		vo.setEndDt("20230118");
		vo.setClickCnt("105");
		vo.setExposeCnt("211");
		vo.setNewWindowYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), BdBannerValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		BdBannerVO vo = sample();
		vo.setBannerNo("");
		assertEquals(1, BdBannerValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		BdBannerVO vo = sample();
		vo.setStartDt("20230230");
		assertFalse(BdBannerValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_startDt_endDt() {
		BdBannerVO vo = sample();
		vo.setStartDt(DtUtil.addDays(vo.getEndDt(), 1));
		assertFalse(BdBannerValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_clickCnt_exposeCnt() {
		BdBannerVO vo = sample();
		vo.setClickCnt(AmtUtil.toStr(AmtUtil.toDec(vo.getExposeCnt()).add(BigDecimal.ONE)));
		assertFalse(BdBannerValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		BdBannerIfRecord record = new BdBannerIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<BdBannerVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(BdBannerIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getBannerNo(), list.get(0).getBannerNo());
		assertEquals(sample().getBannerNm(), list.get(0).getBannerNm());
		assertEquals(sample().getPositionCd(), list.get(0).getPositionCd());
		assertEquals(sample().getImgFileNm(), list.get(0).getImgFileNm());
		assertEquals(sample().getLinkUrl(), list.get(0).getLinkUrl());
		assertEquals(sample().getStartDt(), list.get(0).getStartDt());
		assertEquals(sample().getEndDt(), list.get(0).getEndDt());
		assertEquals(sample().getClickCnt(), list.get(0).getClickCnt());
		assertEquals(sample().getExposeCnt(), list.get(0).getExposeCnt());
		assertEquals(sample().getNewWindowYn(), list.get(0).getNewWindowYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new BdBannerIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new BdBannerIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (BdBannerIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = BdBannerFlow.INIT;
		state = BdBannerFlow.RULE.next("verify", state);
		state = BdBannerFlow.RULE.next("receive", state);
		state = BdBannerFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		BdBannerFlow.RULE.next("complete", BdBannerFlow.INIT);
	}
}
