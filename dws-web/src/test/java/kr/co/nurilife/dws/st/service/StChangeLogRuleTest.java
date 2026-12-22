package kr.co.nurilife.dws.st.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 변경분수집 : 검증, 산식, 연계파일, 상태 전이 */
public class StChangeLogRuleTest {

	private static StChangeLogVO sample() {
		StChangeLogVO vo = new StChangeLogVO();
		vo.setChangeLogNo("SCL00002024001");
		vo.setSrcTableNm("원천테이블명 1");
		vo.setCaptureDt("20230407");
		vo.setInsertCnt("408");
		vo.setUpdateCnt("37");
		vo.setDeleteCnt("163");
		vo.setLastScnNo("LA00007198");
		vo.setDelaySec("17");
		vo.setFullLoadYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), StChangeLogValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		StChangeLogVO vo = sample();
		vo.setChangeLogNo("");
		assertEquals(1, StChangeLogValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		StChangeLogVO vo = sample();
		vo.setCaptureDt("20230230");
		assertFalse(StChangeLogValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		StChangeLogIfRecord record = new StChangeLogIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<StChangeLogVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(StChangeLogIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getChangeLogNo(), list.get(0).getChangeLogNo());
		assertEquals(sample().getSrcTableNm(), list.get(0).getSrcTableNm());
		assertEquals(sample().getCaptureDt(), list.get(0).getCaptureDt());
		assertEquals(sample().getInsertCnt(), list.get(0).getInsertCnt());
		assertEquals(sample().getUpdateCnt(), list.get(0).getUpdateCnt());
		assertEquals(sample().getDeleteCnt(), list.get(0).getDeleteCnt());
		assertEquals(sample().getLastScnNo(), list.get(0).getLastScnNo());
		assertEquals(sample().getDelaySec(), list.get(0).getDelaySec());
		assertEquals(sample().getFullLoadYn(), list.get(0).getFullLoadYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new StChangeLogIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new StChangeLogIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (StChangeLogIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = StChangeLogFlow.INIT;
		state = StChangeLogFlow.RULE.next("extract", state);
		state = StChangeLogFlow.RULE.next("cleanse", state);
		state = StChangeLogFlow.RULE.next("load", state);
		state = StChangeLogFlow.RULE.next("verify", state);
		assertEquals("05", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		StChangeLogFlow.RULE.next("verify", StChangeLogFlow.INIT);
	}
}
