package kr.co.nurilife.ccs.qa.service;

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
 * @Class Name : QaRecordingIfRecord.java
 * @Description : 녹취 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.19     오지은         최초생성
 * @ 2020.10.25     황보람         CSR-2020-0734 개인정보 마스킹 적용
 * @ 2022.05.20     김성훈         CSR-2022-0046 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class QaRecordingIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSQ017";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 549;

	private static final int LEN_GUBUN = 1;
	/** 녹취번호 */
	private static final int LEN_RECORD_NO = 20;
	/** 콜번호 */
	private static final int LEN_CALL_NO = 20;
	/** 녹취일자 */
	private static final int LEN_RECORD_DT = 8;
	/** 상담원명 */
	private static final int LEN_AGENT_NM = 50;
	/** 파일경로명 */
	private static final int LEN_FILE_PATH_NM = 200;
	/** 재생초 */
	private static final int LEN_PLAY_SEC = 6;
	/** 파일크기 */
	private static final int LEN_FILE_SIZE = 12;
	/** 보존기한일자 */
	private static final int LEN_RETENTION_DT = 8;
	/** 암호화여부 */
	private static final int LEN_ENCRYPT_YN = 1;
	/** 문자변환여부 */
	private static final int LEN_STT_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(QaRecordingVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getRecordNo(), LEN_RECORD_NO);
		rec.putText(vo.getCallNo(), LEN_CALL_NO);
		rec.putText(vo.getRecordDt(), LEN_RECORD_DT);
		rec.putText(vo.getAgentNm(), LEN_AGENT_NM);
		rec.putText(vo.getFilePathNm(), LEN_FILE_PATH_NM);
		rec.putNumber(vo.getPlaySec(), LEN_PLAY_SEC);
		rec.putNumber(vo.getFileSize(), LEN_FILE_SIZE);
		rec.putText(vo.getRetentionDt(), LEN_RETENTION_DT);
		rec.putText(vo.getEncryptYn(), LEN_ENCRYPT_YN);
		rec.putText(vo.getSttYn(), LEN_STT_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public QaRecordingVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		QaRecordingVO vo = new QaRecordingVO();
		vo.setRecordNo(rec.getText(LEN_RECORD_NO));
		vo.setCallNo(rec.getText(LEN_CALL_NO));
		vo.setRecordDt(rec.getText(LEN_RECORD_DT));
		vo.setAgentNm(rec.getText(LEN_AGENT_NM));
		vo.setFilePathNm(rec.getText(LEN_FILE_PATH_NM));
		vo.setPlaySec(rec.getNumber(LEN_PLAY_SEC));
		vo.setFileSize(rec.getNumber(LEN_FILE_SIZE));
		vo.setRetentionDt(rec.getText(LEN_RETENTION_DT));
		vo.setEncryptYn(rec.getText(LEN_ENCRYPT_YN));
		vo.setSttYn(rec.getText(LEN_STT_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<QaRecordingVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (QaRecordingVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<QaRecordingVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<QaRecordingVO> list = new ArrayList<QaRecordingVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				QaRecordingVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(QaRecordingVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<QaRecordingVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
