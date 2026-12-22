package kr.co.nurilife.dws.dq.service;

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
 * @Class Name : DqQualityRuleIfRecord.java
 * @Description : 품질규칙 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.05     강민호         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class DqQualityRuleIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "DWSD017";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 779;

	private static final int LEN_GUBUN = 1;
	/** 규칙번호 */
	private static final int LEN_DQ_RULE_NO = 14;
	/** 규칙명 */
	private static final int LEN_DQ_RULE_NM = 200;
	/** 규칙유형 */
	private static final int LEN_RULE_TYPE_CD = 2;
	/** 테이블명 */
	private static final int LEN_TABLE_NM = 60;
	/** 컬럼명 */
	private static final int LEN_COLUMN_NM = 60;
	/** 점검조건 */
	private static final int LEN_RULE_SQL_CN = 200;
	/** 허용오류율 */
	private static final int LEN_THRESHOLD_RATE = 10;
	/** 적용일자 */
	private static final int LEN_APPLY_DT = 8;
	/** 심각도 */
	private static final int LEN_SEVERITY_CD = 1;
	/** 자동보정여부 */
	private static final int LEN_AUTO_FIX_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(DqQualityRuleVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getDqRuleNo(), LEN_DQ_RULE_NO);
		rec.putText(vo.getDqRuleNm(), LEN_DQ_RULE_NM);
		rec.putText(vo.getRuleTypeCd(), LEN_RULE_TYPE_CD);
		rec.putText(vo.getTableNm(), LEN_TABLE_NM);
		rec.putText(vo.getColumnNm(), LEN_COLUMN_NM);
		rec.putText(vo.getRuleSqlCn(), LEN_RULE_SQL_CN);
		rec.putNumber(vo.getThresholdRate(), LEN_THRESHOLD_RATE);
		rec.putText(vo.getApplyDt(), LEN_APPLY_DT);
		rec.putText(vo.getSeverityCd(), LEN_SEVERITY_CD);
		rec.putText(vo.getAutoFixYn(), LEN_AUTO_FIX_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public DqQualityRuleVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		DqQualityRuleVO vo = new DqQualityRuleVO();
		vo.setDqRuleNo(rec.getText(LEN_DQ_RULE_NO));
		vo.setDqRuleNm(rec.getText(LEN_DQ_RULE_NM));
		vo.setRuleTypeCd(rec.getText(LEN_RULE_TYPE_CD));
		vo.setTableNm(rec.getText(LEN_TABLE_NM));
		vo.setColumnNm(rec.getText(LEN_COLUMN_NM));
		vo.setRuleSqlCn(rec.getText(LEN_RULE_SQL_CN));
		vo.setThresholdRate(rec.getNumber(LEN_THRESHOLD_RATE));
		vo.setApplyDt(rec.getText(LEN_APPLY_DT));
		vo.setSeverityCd(rec.getText(LEN_SEVERITY_CD));
		vo.setAutoFixYn(rec.getText(LEN_AUTO_FIX_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<DqQualityRuleVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (DqQualityRuleVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<DqQualityRuleVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<DqQualityRuleVO> list = new ArrayList<DqQualityRuleVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				DqQualityRuleVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(DqQualityRuleVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<DqQualityRuleVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
