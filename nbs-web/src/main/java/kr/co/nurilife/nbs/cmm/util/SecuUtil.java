package kr.co.nurilife.nbs.cmm.util;

import com.nurisecu.crypto.SeedCipher;

/**
 * @Class Name : SecuUtil.java
 * @Description : 개인정보 암호화 (외부 솔루션 nuri-secu 래퍼, 2014 도입 후 CmmUtil AES 대체 예정이었으나 일부만 전환)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.26     박지영         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2011.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class SecuUtil {

	/** 계좌번호 암호화 키 별칭 (솔루션 관리콘솔에 등록) */
	private static final String KEY_ACCT = "NBS_ACCT";
	/** 주민번호 암호화 키 별칭 */
	private static final String KEY_JUMIN = "NBS_JUMIN";

	private SecuUtil() {
	}

	public static String encAcctNo(String acctNo) {
		return SeedCipher.encrypt(acctNo, KEY_ACCT);
	}

	public static String decAcctNo(String enc) {
		return SeedCipher.decrypt(enc, KEY_ACCT);
	}

	public static String encJumin(String jumin) {
		return SeedCipher.encrypt(jumin, KEY_JUMIN);
	}

	public static String decJumin(String enc) {
		return SeedCipher.decrypt(enc, KEY_JUMIN);
	}

	public static String hash(String s) {
		return SeedCipher.hash(s);
	}
}
