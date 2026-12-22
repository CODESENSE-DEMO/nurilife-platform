package kr.co.nurilife.fis.tx.service;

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
 * @Class Name : TxWithholdingIfRecord.java
 * @Description : 원천세 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     박지영         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class TxWithholdingIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FIST019";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 365;

	private static final int LEN_GUBUN = 1;
	/** 원천번호 */
	private static final int LEN_WITHHOLD_NO = 14;
	/** 지급년월 */
	private static final int LEN_PAY_YM = 6;
	/** 소득구분 */
	private static final int LEN_INCOME_TYPE_CD = 2;
	/** 소득자번호 */
	private static final int LEN_EARNER_NO = 10;
	/** 소득자명 */
	private static final int LEN_EARNER_NM = 50;
	/** 지급소득금액 */
	private static final int LEN_INCOME_AMT = 15;
	/** 세율 */
	private static final int LEN_TAX_RATE = 10;
	/** 소득세금액 */
	private static final int LEN_INCOME_TAX_AMT = 13;
	/** 지방소득세금액 */
	private static final int LEN_LOCAL_TAX_AMT = 13;
	/** 신고일자 */
	private static final int LEN_REPORT_DT = 8;
	/** 거주자여부 */
	private static final int LEN_RESIDENT_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(TxWithholdingVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getWithholdNo(), LEN_WITHHOLD_NO);
		rec.putText(vo.getPayYm(), LEN_PAY_YM);
		rec.putText(vo.getIncomeTypeCd(), LEN_INCOME_TYPE_CD);
		rec.putText(vo.getEarnerNo(), LEN_EARNER_NO);
		rec.putText(vo.getEarnerNm(), LEN_EARNER_NM);
		rec.putNumber(vo.getIncomeAmt(), LEN_INCOME_AMT);
		rec.putNumber(vo.getTaxRate(), LEN_TAX_RATE);
		rec.putNumber(vo.getIncomeTaxAmt(), LEN_INCOME_TAX_AMT);
		rec.putNumber(vo.getLocalTaxAmt(), LEN_LOCAL_TAX_AMT);
		rec.putText(vo.getReportDt(), LEN_REPORT_DT);
		rec.putText(vo.getResidentYn(), LEN_RESIDENT_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public TxWithholdingVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		TxWithholdingVO vo = new TxWithholdingVO();
		vo.setWithholdNo(rec.getText(LEN_WITHHOLD_NO));
		vo.setPayYm(rec.getText(LEN_PAY_YM));
		vo.setIncomeTypeCd(rec.getText(LEN_INCOME_TYPE_CD));
		vo.setEarnerNo(rec.getText(LEN_EARNER_NO));
		vo.setEarnerNm(rec.getText(LEN_EARNER_NM));
		vo.setIncomeAmt(rec.getNumber(LEN_INCOME_AMT));
		vo.setTaxRate(rec.getNumber(LEN_TAX_RATE));
		vo.setIncomeTaxAmt(rec.getNumber(LEN_INCOME_TAX_AMT));
		vo.setLocalTaxAmt(rec.getNumber(LEN_LOCAL_TAX_AMT));
		vo.setReportDt(rec.getText(LEN_REPORT_DT));
		vo.setResidentYn(rec.getText(LEN_RESIDENT_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<TxWithholdingVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (TxWithholdingVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<TxWithholdingVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<TxWithholdingVO> list = new ArrayList<TxWithholdingVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				TxWithholdingVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(TxWithholdingVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getIncomeAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<TxWithholdingVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
