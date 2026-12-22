package kr.co.nurilife.cpt.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.math.BigDecimal;

import org.junit.Test;

public class CptCoreTest {

	private static BigDecimal won(String v) {
		return new BigDecimal(v);
	}

	@Test
	public void 인증번호는_한번만_쓸_수_있다() {
		OtpChallenge otp = new OtpChallenge("012345", 0);
		assertEquals(OtpChallenge.Result.MISMATCH, otp.verify("111111", 1));
		assertEquals(OtpChallenge.Result.OK, otp.verify(" 012345 ", 2));
		assertEquals(OtpChallenge.Result.EXPIRED, otp.verify("012345", 3));
		assertTrue(new OtpChallenge(0).getCode().matches("[0-9]{6}"));
	}

	@Test
	public void 인증번호_시간초과와_횟수초과() {
		assertEquals(OtpChallenge.Result.EXPIRED, new OtpChallenge("012345", 0).verify("012345", OtpChallenge.VALID_MILLIS + 1));
		OtpChallenge otp = new OtpChallenge("012345", 0);
		for (int i = 0; i < OtpChallenge.MAX_FAIL; i++) {
			otp.verify("x", 1);
		}
		assertEquals(OtpChallenge.Result.LOCKED, otp.verify("012345", 1));
	}

	@Test
	public void 비밀번호_규칙() {
		assertTrue(PasswordPolicy.violations("Nuri!9247", "hong01").isEmpty());
		assertTrue(PasswordPolicy.violations("nurilife92", "hong01").isEmpty());
		assertFalse(PasswordPolicy.violations("nuri9247", "hong01").isEmpty());
		assertFalse(PasswordPolicy.violations("Hong01!924", "hong01").isEmpty());
		assertFalse(PasswordPolicy.violations("Nuri!abc92", "hong01").isEmpty());
		assertFalse(PasswordPolicy.violations("Nuri!77792", "hong01").isEmpty());
		assertFalse(PasswordPolicy.violations("Nuri!32192", "hong01").isEmpty());
		assertEquals(1, PasswordPolicy.violations(null, null).size());
	}

	@Test
	public void 해지공제는_7년이면_없어진다() {
		assertEquals(won("600000"), SurrenderSimulator.deduction(won("1200000"), 240, 42));
		assertEquals(won("400000"), SurrenderSimulator.surrenderValue(won("1000000"), won("1200000"), 240, 42));
		assertEquals(won("1000000"), SurrenderSimulator.surrenderValue(won("1000000"), won("1200000"), 240, 84));
		assertEquals(BigDecimal.ZERO, SurrenderSimulator.surrenderValue(won("100000"), won("1200000"), 240, 1));
	}

	@Test
	public void 대출한도는_기존대출을_빼고_만원단위() {
		assertEquals("4470000", SurrenderSimulator.loanLimit(won("10000000"), won("50"), won("500000"), won("21234")).toPlainString());
		assertEquals("0", SurrenderSimulator.loanLimit(won("100000"), won("50"), won("500000"), won("0")).toPlainString());
	}
}
