package kr.co.nurilife.common.io;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class FixedRecordTest {

	@Test
	public void 조립하고_해석하면_같은_값() {
		byte[] rec = new FixedRecord(30).putText("홍길동", 10).putNumber("1500", 10).putNumber("-7", 10).toBytes();
		FixedRecord in = new FixedRecord(rec, 30);
		assertEquals("홍길동", in.getText(10));
		assertEquals("1500", in.getNumber(10));
		assertEquals("-7", in.getNumber(10));
	}

	@Test
	public void 한글은_글자_중간에서_잘리지_않는다() {
		assertEquals("보험", new FixedRecord(new FixedRecord(5).putText("보험료", 5).toBytes(), 5).getText(5));
	}

	@Test(expected = IllegalArgumentException.class)
	public void 금액이_자릿수를_넘으면_예외() {
		new FixedRecord(3).putNumber("1234", 3);
	}
}
