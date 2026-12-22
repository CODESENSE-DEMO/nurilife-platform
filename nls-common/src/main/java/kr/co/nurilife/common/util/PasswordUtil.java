package kr.co.nurilife.common.util;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * @Class Name : PasswordUtil.java
 * @Description : 비밀번호 단방향 해시 (PBKDF2-SHA512). 저장형식 = 반복횟수:솔트:해시
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     오지은        최초생성
 *
 * @author 누리생명 공통개발파트 (오지은)
 * @since 2018.03.05
 * @version 1.0
 */
public final class PasswordUtil {

	private static final int ITERATIONS = 210000;
	private static final int KEY_BITS = 512;

	private PasswordUtil() {
	}

	public static String hash(String password) {
		byte[] salt = new byte[16];
		new SecureRandom().nextBytes(salt);
		Base64.Encoder enc = Base64.getEncoder();
		return ITERATIONS + ":" + enc.encodeToString(salt) + ":" + enc.encodeToString(derive(password, salt, ITERATIONS));
	}

	public static boolean matches(String password, String stored) {
		if (password == null || stored == null) {
			return false;
		}
		String[] parts = stored.split(":");
		if (parts.length != 3) {
			return false;
		}
		byte[] expected = Base64.getDecoder().decode(parts[2]);
		return MessageDigest.isEqual(expected, derive(password, Base64.getDecoder().decode(parts[1]), Integer.parseInt(parts[0])));
	}

	private static byte[] derive(String password, byte[] salt, int iterations) {
		try {
			return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA512")
					.generateSecret(new PBEKeySpec(password.toCharArray(), salt, iterations, KEY_BITS)).getEncoded();
		} catch (GeneralSecurityException e) {
			throw new IllegalStateException("PBKDF2 를 사용할 수 없습니다.", e);
		}
	}
}
