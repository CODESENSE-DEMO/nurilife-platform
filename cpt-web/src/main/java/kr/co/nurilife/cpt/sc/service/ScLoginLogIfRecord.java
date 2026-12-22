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
 * @Class Name : ScLoginLogIfRecord.java
 * @Description : 로그인기록 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.17     최동욱         최초생성
 * @ 2020.06.04     최동욱         CSR-2020-0751 개인정보 마스킹 적용
 * @ 2023.10.01     정수진         CSR-2023-0665 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ScLoginLogIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CPTS018";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 387;

	private static final int LEN_GUBUN = 1;
	/** 기록번호 */
	private static final int LEN_LOGIN_LOG_NO = 20;
	/** 회원번호 */
	private static final int LEN_MEMBER_NO = 14;
	/** 로그인ID */
	private static final int LEN_LOGIN_ID = 20;
	/** 회원명 */
	private static final int LEN_MEMBER_NM = 50;
	/** 로그인일자 */
	private static final int LEN_LOGIN_DT = 8;
	/** 로그인시각 */
	private static final int LEN_LOGIN_TM = 6;
	/** 접속IP */
	private static final int LEN_LOGIN_IP = 40;
	/** 인증수단 */
	private static final int LEN_AUTH_TYPE_CD = 2;
	/** 연속실패횟수 */
	private static final int LEN_FAIL_CNT = 3;
	/** 성공여부 */
	private static final int LEN_SUCCESS_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(ScLoginLogVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getLoginLogNo(), LEN_LOGIN_LOG_NO);
		rec.putText(vo.getMemberNo(), LEN_MEMBER_NO);
		rec.putText(vo.getLoginId(), LEN_LOGIN_ID);
		rec.putText(vo.getMemberNm(), LEN_MEMBER_NM);
		rec.putText(vo.getLoginDt(), LEN_LOGIN_DT);
		rec.putText(vo.getLoginTm(), LEN_LOGIN_TM);
		rec.putText(vo.getLoginIp(), LEN_LOGIN_IP);
		rec.putText(vo.getAuthTypeCd(), LEN_AUTH_TYPE_CD);
		rec.putNumber(vo.getFailCnt(), LEN_FAIL_CNT);
		rec.putText(vo.getSuccessYn(), LEN_SUCCESS_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public ScLoginLogVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		ScLoginLogVO vo = new ScLoginLogVO();
		vo.setLoginLogNo(rec.getText(LEN_LOGIN_LOG_NO));
		vo.setMemberNo(rec.getText(LEN_MEMBER_NO));
		vo.setLoginId(rec.getText(LEN_LOGIN_ID));
		vo.setMemberNm(rec.getText(LEN_MEMBER_NM));
		vo.setLoginDt(rec.getText(LEN_LOGIN_DT));
		vo.setLoginTm(rec.getText(LEN_LOGIN_TM));
		vo.setLoginIp(rec.getText(LEN_LOGIN_IP));
		vo.setAuthTypeCd(rec.getText(LEN_AUTH_TYPE_CD));
		vo.setFailCnt(rec.getNumber(LEN_FAIL_CNT));
		vo.setSuccessYn(rec.getText(LEN_SUCCESS_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<ScLoginLogVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (ScLoginLogVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<ScLoginLogVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<ScLoginLogVO> list = new ArrayList<ScLoginLogVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				ScLoginLogVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(ScLoginLogVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<ScLoginLogVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
