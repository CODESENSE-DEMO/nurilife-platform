package kr.co.nurilife.cpt.mb.service;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import kr.co.nurilife.common.io.FixedRecord;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.ValidUtil;

/**
 * @Class Name : MbMemberIfRecord.java
 * @Description : 포털회원 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.10     한승우         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class MbMemberIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CPTM001";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 454;

	private static final int LEN_GUBUN = 1;
	/** 회원번호 */
	private static final int LEN_MEMBER_NO = 14;
	/** 로그인ID */
	private static final int LEN_LOGIN_ID = 20;
	/** 회원명 */
	private static final int LEN_MEMBER_NM = 50;
	/** 생년월일 */
	private static final int LEN_BIRTH_DT = 8;
	/** 휴대폰번호 */
	private static final int LEN_MOBILE_NO = 20;
	/** 이메일 */
	private static final int LEN_EMAIL_ADDR = 100;
	/** 가입일자 */
	private static final int LEN_JOIN_DT = 8;
	/** 최종로그인일자 */
	private static final int LEN_LAST_LOGIN_DT = 8;
	/** 비밀번호오류횟수 */
	private static final int LEN_PWD_FAIL_CNT = 2;
	/** 휴면여부 */
	private static final int LEN_DORMANT_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(MbMemberVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getMemberNo(), LEN_MEMBER_NO);
		rec.putText(vo.getLoginId(), LEN_LOGIN_ID);
		rec.putText(vo.getMemberNm(), LEN_MEMBER_NM);
		rec.putText(vo.getBirthDt(), LEN_BIRTH_DT);
		rec.putText(vo.getMobileNo(), LEN_MOBILE_NO);
		rec.putText(vo.getEmailAddr(), LEN_EMAIL_ADDR);
		rec.putText(vo.getJoinDt(), LEN_JOIN_DT);
		rec.putText(vo.getLastLoginDt(), LEN_LAST_LOGIN_DT);
		rec.putNumber(vo.getPwdFailCnt(), LEN_PWD_FAIL_CNT);
		rec.putText(vo.getDormantYn(), LEN_DORMANT_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public MbMemberVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		MbMemberVO vo = new MbMemberVO();
		vo.setMemberNo(rec.getText(LEN_MEMBER_NO));
		vo.setLoginId(rec.getText(LEN_LOGIN_ID));
		vo.setMemberNm(rec.getText(LEN_MEMBER_NM));
		vo.setBirthDt(rec.getText(LEN_BIRTH_DT));
		vo.setMobileNo(rec.getText(LEN_MOBILE_NO));
		vo.setEmailAddr(rec.getText(LEN_EMAIL_ADDR));
		vo.setJoinDt(rec.getText(LEN_JOIN_DT));
		vo.setLastLoginDt(rec.getText(LEN_LAST_LOGIN_DT));
		vo.setPwdFailCnt(rec.getNumber(LEN_PWD_FAIL_CNT));
		vo.setDormantYn(rec.getText(LEN_DORMANT_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<MbMemberVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (MbMemberVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<MbMemberVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<MbMemberVO> list = new ArrayList<MbMemberVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				MbMemberVO vo = parse(line.getBytes(ValidUtil.MS949));
				list.add(vo);
				accumulate(vo);
			} else if (line.startsWith("T")) {
				trailer = true;
				checkTrailer(line);
			}
		}
		if (!trailer) {
			throw new IOException("트레일러가 없습니다. 전송이 중간에 끊긴 파일일 수 있습니다.");
		}
		return list;
	}

	private void checkTrailer(String line) throws IOException {
		FixedRecord rec = new FixedRecord(line.getBytes(ValidUtil.MS949), LENGTH);
		rec.getText(LEN_GUBUN);
		int cnt = Integer.parseInt(rec.getNumber(9));
		BigDecimal amt = AmtUtil.toDec(rec.getNumber(20));
		if (cnt != totalCnt || amt.compareTo(totalAmt) != 0) {
			throw new IOException("트레일러 불일치. 건수 " + cnt + "/" + totalCnt + ", 금액 " + amt + "/" + totalAmt);
		}
	}

	private void accumulate(MbMemberVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<MbMemberVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
