package kr.co.nurilife.cpt.my.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.AmtUtil;

import org.junit.Test;

/** 해약환급금조회 : 검증, 산식, 연계파일, 상태 전이 */
public class MySimulationRuleTest {

	private static MySimulationVO sample() {
		MySimulationVO vo = new MySimulationVO();
		vo.setSimulNo("MS000002024001");
		vo.setContNo("CO00002526");
		vo.setMemberNm("김민준");
		vo.setBaseDt("20220905");
		vo.setPaidPremAmt("2500000");
		vo.setReserveAmt("2500000");
		vo.setSurrenderAmt("1000000");
		vo.setLoanAmt("1000000");
		vo.setNetAmt("0");
		vo.setReturnRate("26.2");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), MySimulationValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		MySimulationVO vo = sample();
		vo.setSimulNo("");
		assertEquals(1, MySimulationValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		MySimulationVO vo = sample();
		vo.setBaseDt("20230230");
		assertFalse(MySimulationValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_netAmt_surrenderAmt() {
		MySimulationVO vo = sample();
		vo.setNetAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getSurrenderAmt()).subtract(AmtUtil.toDec(vo.getLoanAmt())).add(BigDecimal.ONE)));
		assertFalse(MySimulationValidator.validate(vo).isEmpty());
	}

	@Test
	public void 산식계산_netAmt() {
		MySimulationVO vo = sample();
		vo.setNetAmt("0");
		MySimulationValidator.calculate(vo);
		assertEquals("0", vo.getNetAmt());
		assertTrue(MySimulationValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_surrenderAmt_reserveAmt() {
		MySimulationVO vo = sample();
		vo.setSurrenderAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getReserveAmt()).add(BigDecimal.ONE)));
		assertFalse(MySimulationValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		MySimulationIfRecord record = new MySimulationIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<MySimulationVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(MySimulationIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getSimulNo(), list.get(0).getSimulNo());
		assertEquals(sample().getContNo(), list.get(0).getContNo());
		assertEquals(sample().getMemberNm(), list.get(0).getMemberNm());
		assertEquals(sample().getBaseDt(), list.get(0).getBaseDt());
		assertEquals(sample().getPaidPremAmt(), list.get(0).getPaidPremAmt());
		assertEquals(sample().getReserveAmt(), list.get(0).getReserveAmt());
		assertEquals(sample().getSurrenderAmt(), list.get(0).getSurrenderAmt());
		assertEquals(sample().getLoanAmt(), list.get(0).getLoanAmt());
		assertEquals(sample().getNetAmt(), list.get(0).getNetAmt());
		assertEquals(sample().getReturnRate(), list.get(0).getReturnRate());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new MySimulationIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new MySimulationIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (MySimulationIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = MySimulationFlow.INIT;
		state = MySimulationFlow.RULE.next("verify", state);
		state = MySimulationFlow.RULE.next("receive", state);
		state = MySimulationFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		MySimulationFlow.RULE.next("complete", MySimulationFlow.INIT);
	}
}
