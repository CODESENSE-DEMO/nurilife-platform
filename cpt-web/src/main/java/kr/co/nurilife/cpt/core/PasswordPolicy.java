package kr.co.nurilife.cpt.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** 회원 비밀번호 규칙. 2종류 조합은 10자, 3종류 이상은 8자부터 */
public final class PasswordPolicy {

	private static final int MAX_LEN = 64;
	private static final int RUN_LEN = 3;

	private PasswordPolicy() {
	}

	/** 위반 사유 목록. 통과하면 빈 목록 */
	public static List<String> violations(String password, String userId) {
		List<String> errors = new ArrayList<String>();
		if (password == null || password.isEmpty()) {
			errors.add("비밀번호를 입력하세요.");
			return errors;
		}
		int kinds = kinds(password);
		if (kinds < 2) {
			errors.add("영문 대문자, 소문자, 숫자, 특수문자 중 두 종류 이상을 섞어야 합니다.");
		}
		int min = kinds >= 3 ? 8 : 10;
		if (password.length() < min || password.length() > MAX_LEN) {
			errors.add("비밀번호는 " + min + "자 이상 " + MAX_LEN + "자 이하여야 합니다.");
		}
		if (userId != null && userId.length() >= 4 && password.toLowerCase(Locale.ROOT).contains(userId.toLowerCase(Locale.ROOT))) {
			errors.add("아이디를 포함할 수 없습니다.");
		}
		if (hasRun(password)) {
			errors.add("같은 문자나 연속된 문자를 " + RUN_LEN + "자 이상 쓸 수 없습니다.");
		}
		return errors;
	}

	private static int kinds(String password) {
		boolean upper = false;
		boolean lower = false;
		boolean digit = false;
		boolean special = false;
		for (char c : password.toCharArray()) {
			if (c >= 'A' && c <= 'Z') {
				upper = true;
			} else if (c >= 'a' && c <= 'z') {
				lower = true;
			} else if (c >= '0' && c <= '9') {
				digit = true;
			} else {
				special = true;
			}
		}
		return (upper ? 1 : 0) + (lower ? 1 : 0) + (digit ? 1 : 0) + (special ? 1 : 0);
	}

	/** aaa, abc, 321 처럼 차이가 일정하게 0, 1, -1 인 구간 */
	private static boolean hasRun(String password) {
		int run = 1;
		int prevStep = Integer.MAX_VALUE;
		for (int i = 1; i < password.length(); i++) {
			int step = password.charAt(i) - password.charAt(i - 1);
			boolean plain = Character.isLetterOrDigit(password.charAt(i)) && Character.isLetterOrDigit(password.charAt(i - 1));
			if (!plain || Math.abs(step) > 1) {
				run = 1;
				prevStep = Integer.MAX_VALUE;
				continue;
			}
			run = step == prevStep ? run + 1 : 2;
			prevStep = step;
			if (run >= RUN_LEN) {
				return true;
			}
		}
		return false;
	}
}
