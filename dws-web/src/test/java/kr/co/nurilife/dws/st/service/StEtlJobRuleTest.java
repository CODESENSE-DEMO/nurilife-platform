package kr.co.nurilife.dws.st.service;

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

import org.junit.Test;

/** 적재작업 : 검증, 산식, 연계파일, 상태 전이 */
public class StEtlJobRuleTest {

	private static StEtlJobVO sample() {
		StEtlJobVO vo = new StEtlJobVO();
		vo.setEtlJobNo("SEJ00002024001");
		vo.setEtlJobNm("작업명 1");
		vo.setSrcSysCd("SR1694");
		vo.setSrcTableNm("원천테이블명 1");
		vo.setTgtTableNm("대상테이블명 1");
		vo.setCycleCd("01");
		vo.setBaseDt("20220505");
		vo.setReadCnt("45");
		vo.setWriteCnt("22");
		vo.setElapsedSec("21");
		vo.setParallelYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), StEtlJobValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		StEtlJobVO vo = sample();
		vo.setEtlJobNo("");
		assertEquals(1, StEtlJobValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		StEtlJobVO vo = sample();
		vo.setBaseDt("20230230");
		assertFalse(StEtlJobValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_writeCnt_readCnt() {
		StEtlJobVO vo = sample();
		vo.setWriteCnt(AmtUtil.toStr(AmtUtil.toDec(vo.getReadCnt()).add(BigDecimal.ONE)));
		assertFalse(StEtlJobValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		StEtlJobIfRecord record = new StEtlJobIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<StEtlJobVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(StEtlJobIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getEtlJobNo(), list.get(0).getEtlJobNo());
		assertEquals(sample().getEtlJobNm(), list.get(0).getEtlJobNm());
		assertEquals(sample().getSrcSysCd(), list.get(0).getSrcSysCd());
		assertEquals(sample().getSrcTableNm(), list.get(0).getSrcTableNm());
		assertEquals(sample().getTgtTableNm(), list.get(0).getTgtTableNm());
		assertEquals(sample().getCycleCd(), list.get(0).getCycleCd());
		assertEquals(sample().getBaseDt(), list.get(0).getBaseDt());
		assertEquals(sample().getReadCnt(), list.get(0).getReadCnt());
		assertEquals(sample().getWriteCnt(), list.get(0).getWriteCnt());
		assertEquals(sample().getElapsedSec(), list.get(0).getElapsedSec());
		assertEquals(sample().getParallelYn(), list.get(0).getParallelYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new StEtlJobIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new StEtlJobIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (StEtlJobIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = StEtlJobFlow.INIT;
		state = StEtlJobFlow.RULE.next("extract", state);
		state = StEtlJobFlow.RULE.next("cleanse", state);
		state = StEtlJobFlow.RULE.next("load", state);
		state = StEtlJobFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		StEtlJobFlow.RULE.next("verify", StEtlJobFlow.INIT);
	}
}
