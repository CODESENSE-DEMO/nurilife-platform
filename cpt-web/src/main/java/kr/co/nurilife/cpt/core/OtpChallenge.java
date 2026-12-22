package kr.co.nurilife.cpt.core;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.nio.charset.StandardCharsets;

/** 휴대폰/이메일 인증번호 한 건 */
public class OtpChallenge {

	/** 확인 결과 */
	public enum Result {
		OK, MISMATCH, EXPIRED, LOCKED
	}

	static final long VALID_MILLIS = 3 * 60 * 1000L;
	static final int MAX_FAIL = 5;

	private static final SecureRandom RANDOM = new SecureRandom();

	private final String code;
	private final long issuedAt;
	private int failCnt;
	private boolean used;

	public OtpChallenge(long now) {
		this(String.format("%06d", RANDOM.nextInt(1000000)), now);
	}

	OtpChallenge(String code, long now) {
		this.code = code;
		this.issuedAt = now;
	}

	/** 발송에만 쓴다. 로그에 남기지 말 것 */
	public String getCode() {
		return code;
	}

	public synchronized Result verify(String input, long now) {
		if (used || now - issuedAt > VALID_MILLIS) {
			return Result.EXPIRED;
		}
		if (failCnt >= MAX_FAIL) {
			return Result.LOCKED;
		}
		byte[] expected = code.getBytes(StandardCharsets.UTF_8);
		if (input == null || !MessageDigest.isEqual(expected, input.trim().getBytes(StandardCharsets.UTF_8))) {
			failCnt++;
			return failCnt >= MAX_FAIL ? Result.LOCKED : Result.MISMATCH;
		}
		used = true;
		return Result.OK;
	}
}
