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
 * @Class Name : ScFraudAlertIfRecord.java
 * @Description : 이상거래탐지 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     오지은         최초생성
 * @ 2021.03.06     조은비         CSR-2021-0403 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ScFraudAlertIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CPTS020";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 377;

	private static final int LEN_GUBUN = 1;
	/** 탐지번호 */
	private static final int LEN_ALERT_NO = 14;
	/** 회원번호 */
	private static final int LEN_MEMBER_NO = 14;
	/** 회원명 */
	private static final int LEN_MEMBER_NM = 50;
	/** 탐지일자 */
	private static final int LEN_DETECT_DT = 8;
	/** 탐지규칙 */
	private static final int LEN_RULE_CD = 2;
	/** 위험점수 */
	private static final int LEN_RISK_SCORE = 4;
	/** 거래금액 */
	private static final int LEN_TRAN_AMT = 13;
	/** 접속IP */
	private static final int LEN_ACCESS_IP = 40;
	/** 차단여부 */
	private static final int LEN_BLOCK_YN = 1;
	/** 해제일자 */
	private static final int LEN_RELEASE_DT = 8;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(ScFraudAlertVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getAlertNo(), LEN_ALERT_NO);
		rec.putText(vo.getMemberNo(), LEN_MEMBER_NO);
		rec.putText(vo.getMemberNm(), LEN_MEMBER_NM);
		rec.putText(vo.getDetectDt(), LEN_DETECT_DT);
		rec.putText(vo.getRuleCd(), LEN_RULE_CD);
		rec.putNumber(vo.getRiskScore(), LEN_RISK_SCORE);
		rec.putNumber(vo.getTranAmt(), LEN_TRAN_AMT);
		rec.putText(vo.getAccessIp(), LEN_ACCESS_IP);
		rec.putText(vo.getBlockYn(), LEN_BLOCK_YN);
		rec.putText(vo.getReleaseDt(), LEN_RELEASE_DT);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public ScFraudAlertVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		ScFraudAlertVO vo = new ScFraudAlertVO();
		vo.setAlertNo(rec.getText(LEN_ALERT_NO));
		vo.setMemberNo(rec.getText(LEN_MEMBER_NO));
		vo.setMemberNm(rec.getText(LEN_MEMBER_NM));
		vo.setDetectDt(rec.getText(LEN_DETECT_DT));
		vo.setRuleCd(rec.getText(LEN_RULE_CD));
		vo.setRiskScore(rec.getNumber(LEN_RISK_SCORE));
		vo.setTranAmt(rec.getNumber(LEN_TRAN_AMT));
		vo.setAccessIp(rec.getText(LEN_ACCESS_IP));
		vo.setBlockYn(rec.getText(LEN_BLOCK_YN));
		vo.setReleaseDt(rec.getText(LEN_RELEASE_DT));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<ScFraudAlertVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (ScFraudAlertVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<ScFraudAlertVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<ScFraudAlertVO> list = new ArrayList<ScFraudAlertVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				ScFraudAlertVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(ScFraudAlertVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getTranAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<ScFraudAlertVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
