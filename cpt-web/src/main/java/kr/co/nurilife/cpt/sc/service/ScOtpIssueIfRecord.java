package kr.co.nurilife.cpt.sc.service;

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
 * @Class Name : ScOtpIssueIfRecord.java
 * @Description : 인증번호발급 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.25     장혜린         최초생성
 * @ 2020.01.03     김성훈         CSR-2020-0710 운영 오류 수정
 * @ 2021.08.26     권혁진         CSR-2021-0501 컬럼 추가에 따른 수정
 * @ 2023.07.20     윤태식         CSR-2023-0072 조회조건 추가
 * @ 2024.02.10     박지영         CSR-2024-0253 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ScOtpIssueIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CPTS019";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 409;

	private static final int LEN_GUBUN = 1;
	/** 발급번호 */
	private static final int LEN_OTP_NO = 20;
	/** 회원번호 */
	private static final int LEN_MEMBER_NO = 14;
	/** 회원명 */
	private static final int LEN_MEMBER_NM = 50;
	/** 수신번호 */
	private static final int LEN_MOBILE_NO = 20;
	/** 사용목적 */
	private static final int LEN_PURPOSE_CD = 2;
	/** 발급일자 */
	private static final int LEN_ISSUE_DT = 8;
	/** 유효초 */
	private static final int LEN_EXPIRE_SEC = 5;
	/** 입력횟수 */
	private static final int LEN_TRY_CNT = 2;
	/** 인증완료여부 */
	private static final int LEN_VERIFY_YN = 1;
	/** 인증번호해시 */
	private static final int LEN_OTP_HASH = 64;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(ScOtpIssueVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getOtpNo(), LEN_OTP_NO);
		rec.putText(vo.getMemberNo(), LEN_MEMBER_NO);
		rec.putText(vo.getMemberNm(), LEN_MEMBER_NM);
		rec.putText(vo.getMobileNo(), LEN_MOBILE_NO);
		rec.putText(vo.getPurposeCd(), LEN_PURPOSE_CD);
		rec.putText(vo.getIssueDt(), LEN_ISSUE_DT);
		rec.putNumber(vo.getExpireSec(), LEN_EXPIRE_SEC);
		rec.putNumber(vo.getTryCnt(), LEN_TRY_CNT);
		rec.putText(vo.getVerifyYn(), LEN_VERIFY_YN);
		rec.putText(vo.getOtpHash(), LEN_OTP_HASH);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public ScOtpIssueVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		ScOtpIssueVO vo = new ScOtpIssueVO();
		vo.setOtpNo(rec.getText(LEN_OTP_NO));
		vo.setMemberNo(rec.getText(LEN_MEMBER_NO));
		vo.setMemberNm(rec.getText(LEN_MEMBER_NM));
		vo.setMobileNo(rec.getText(LEN_MOBILE_NO));
		vo.setPurposeCd(rec.getText(LEN_PURPOSE_CD));
		vo.setIssueDt(rec.getText(LEN_ISSUE_DT));
		vo.setExpireSec(rec.getNumber(LEN_EXPIRE_SEC));
		vo.setTryCnt(rec.getNumber(LEN_TRY_CNT));
		vo.setVerifyYn(rec.getText(LEN_VERIFY_YN));
		vo.setOtpHash(rec.getText(LEN_OTP_HASH));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<ScOtpIssueVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (ScOtpIssueVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<ScOtpIssueVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<ScOtpIssueVO> list = new ArrayList<ScOtpIssueVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				ScOtpIssueVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(ScOtpIssueVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<ScOtpIssueVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
