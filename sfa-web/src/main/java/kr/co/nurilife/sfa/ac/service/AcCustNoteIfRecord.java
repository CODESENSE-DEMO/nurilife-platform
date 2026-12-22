package kr.co.nurilife.sfa.ac.service;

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
 * @Class Name : AcCustNoteIfRecord.java
 * @Description : 고객메모 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.10     임재현         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class AcCustNoteIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAA007";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 524;

	private static final int LEN_GUBUN = 1;
	/** 메모번호 */
	private static final int LEN_NOTE_NO = 14;
	/** 고객번호 */
	private static final int LEN_CUST_NO = 10;
	/** 고객명 */
	private static final int LEN_CUST_NM = 50;
	/** 작성설계사 */
	private static final int LEN_AGENT_CD = 8;
	/** 작성일자 */
	private static final int LEN_NOTE_DT = 8;
	/** 메모유형 */
	private static final int LEN_NOTE_TYPE_CD = 2;
	/** 메모내용 */
	private static final int LEN_NOTE_CN = 200;
	/** 중요여부 */
	private static final int LEN_IMPORTANT_YN = 1;
	/** 후속조치일자 */
	private static final int LEN_FOLLOW_UP_DT = 8;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(AcCustNoteVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getNoteNo(), LEN_NOTE_NO);
		rec.putText(vo.getCustNo(), LEN_CUST_NO);
		rec.putText(vo.getCustNm(), LEN_CUST_NM);
		rec.putText(vo.getAgentCd(), LEN_AGENT_CD);
		rec.putText(vo.getNoteDt(), LEN_NOTE_DT);
		rec.putText(vo.getNoteTypeCd(), LEN_NOTE_TYPE_CD);
		rec.putText(vo.getNoteCn(), LEN_NOTE_CN);
		rec.putText(vo.getImportantYn(), LEN_IMPORTANT_YN);
		rec.putText(vo.getFollowUpDt(), LEN_FOLLOW_UP_DT);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public AcCustNoteVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		AcCustNoteVO vo = new AcCustNoteVO();
		vo.setNoteNo(rec.getText(LEN_NOTE_NO));
		vo.setCustNo(rec.getText(LEN_CUST_NO));
		vo.setCustNm(rec.getText(LEN_CUST_NM));
		vo.setAgentCd(rec.getText(LEN_AGENT_CD));
		vo.setNoteDt(rec.getText(LEN_NOTE_DT));
		vo.setNoteTypeCd(rec.getText(LEN_NOTE_TYPE_CD));
		vo.setNoteCn(rec.getText(LEN_NOTE_CN));
		vo.setImportantYn(rec.getText(LEN_IMPORTANT_YN));
		vo.setFollowUpDt(rec.getText(LEN_FOLLOW_UP_DT));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<AcCustNoteVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (AcCustNoteVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<AcCustNoteVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<AcCustNoteVO> list = new ArrayList<AcCustNoteVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				AcCustNoteVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(AcCustNoteVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<AcCustNoteVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
