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
 * @Class Name : TxVatReportIfRecord.java
 * @Description : 부가세신고 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.05     이정민         최초생성
 * @ 2021.08.03     오지은         CSR-2021-0681 개인정보 마스킹 적용
 * @ 2022.01.06     황보람         CSR-2022-0461 권한 체크 추가
 * @ 2023.07.13     권혁진         CSR-2023-0034 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class TxVatReportIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FIST020";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 376;

	private static final int LEN_GUBUN = 1;
	/** 신고번호 */
	private static final int LEN_VAT_REPORT_NO = 14;
	/** 신고연도 */
	private static final int LEN_VAT_YY = 4;
	/** 신고기수 */
	private static final int LEN_VAT_TERM_CD = 1;
	/** 신고일자 */
	private static final int LEN_REPORT_DT = 8;
	/** 매출금액 */
	private static final int LEN_SALES_AMT = 15;
	/** 매입금액 */
	private static final int LEN_PURCHASE_AMT = 15;
	/** 매출세액금액 */
	private static final int LEN_SALES_TAX_AMT = 15;
	/** 매입세액금액 */
	private static final int LEN_PURCHASE_TAX_AMT = 15;
	/** 납부세액금액 */
	private static final int LEN_PAY_TAX_AMT = 16;
	/** 관할세무서명 */
	private static final int LEN_TAX_OFFICE_NM = 50;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(TxVatReportVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getVatReportNo(), LEN_VAT_REPORT_NO);
		rec.putText(vo.getVatYy(), LEN_VAT_YY);
		rec.putText(vo.getVatTermCd(), LEN_VAT_TERM_CD);
		rec.putText(vo.getReportDt(), LEN_REPORT_DT);
		rec.putNumber(vo.getSalesAmt(), LEN_SALES_AMT);
		rec.putNumber(vo.getPurchaseAmt(), LEN_PURCHASE_AMT);
		rec.putNumber(vo.getSalesTaxAmt(), LEN_SALES_TAX_AMT);
		rec.putNumber(vo.getPurchaseTaxAmt(), LEN_PURCHASE_TAX_AMT);
		rec.putNumber(vo.getPayTaxAmt(), LEN_PAY_TAX_AMT);
		rec.putText(vo.getTaxOfficeNm(), LEN_TAX_OFFICE_NM);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public TxVatReportVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		TxVatReportVO vo = new TxVatReportVO();
		vo.setVatReportNo(rec.getText(LEN_VAT_REPORT_NO));
		vo.setVatYy(rec.getText(LEN_VAT_YY));
		vo.setVatTermCd(rec.getText(LEN_VAT_TERM_CD));
		vo.setReportDt(rec.getText(LEN_REPORT_DT));
		vo.setSalesAmt(rec.getNumber(LEN_SALES_AMT));
		vo.setPurchaseAmt(rec.getNumber(LEN_PURCHASE_AMT));
		vo.setSalesTaxAmt(rec.getNumber(LEN_SALES_TAX_AMT));
		vo.setPurchaseTaxAmt(rec.getNumber(LEN_PURCHASE_TAX_AMT));
		vo.setPayTaxAmt(rec.getNumber(LEN_PAY_TAX_AMT));
		vo.setTaxOfficeNm(rec.getText(LEN_TAX_OFFICE_NM));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<TxVatReportVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (TxVatReportVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<TxVatReportVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<TxVatReportVO> list = new ArrayList<TxVatReportVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				TxVatReportVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(TxVatReportVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getSalesAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<TxVatReportVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
