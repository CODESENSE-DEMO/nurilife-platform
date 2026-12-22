package kr.co.nurilife.ccs.sm.service;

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

/** 우편발송 : 검증, 산식, 연계파일, 상태 전이 */
public class SmDmRuleTest {

	private static SmDmVO sample() {
		SmDmVO vo = new SmDmVO();
		vo.setDmNo("SD000002024001");
		vo.setSendDt("20220807");
		vo.setDmTypeCd("05");
		vo.setRecvNm("최지우");
		vo.setZip("20139");
		vo.setAddr("주소 1");
		vo.setRegisterNo("RE00001608");
		vo.setPostageAmt("300000");
		vo.setReturnYn("N");
		vo.setReturnDt("20220825");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), SmDmValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		SmDmVO vo = sample();
		vo.setDmNo("");
		assertEquals(1, SmDmValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		SmDmVO vo = sample();
		vo.setSendDt("20230230");
		assertFalse(SmDmValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_sendDt_returnDt() {
		SmDmVO vo = sample();
		vo.setSendDt(DtUtil.addDays(vo.getReturnDt(), 1));
		assertFalse(SmDmValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		SmDmIfRecord record = new SmDmIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<SmDmVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(SmDmIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getDmNo(), list.get(0).getDmNo());
		assertEquals(sample().getSendDt(), list.get(0).getSendDt());
		assertEquals(sample().getDmTypeCd(), list.get(0).getDmTypeCd());
		assertEquals(sample().getRecvNm(), list.get(0).getRecvNm());
		assertEquals(sample().getZip(), list.get(0).getZip());
		assertEquals(sample().getAddr(), list.get(0).getAddr());
		assertEquals(sample().getRegisterNo(), list.get(0).getRegisterNo());
		assertEquals(sample().getPostageAmt(), list.get(0).getPostageAmt());
		assertEquals(sample().getReturnYn(), list.get(0).getReturnYn());
		assertEquals(sample().getReturnDt(), list.get(0).getReturnDt());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new SmDmIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new SmDmIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (SmDmIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = SmDmFlow.INIT;
		state = SmDmFlow.RULE.next("allocate", state);
		state = SmDmFlow.RULE.next("begin", state);
		state = SmDmFlow.RULE.next("finish", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		SmDmFlow.RULE.next("finish", SmDmFlow.INIT);
	}
}
