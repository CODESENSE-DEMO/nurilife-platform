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
 * @Class Name : TxTaxInvoiceIfRecord.java
 * @Description : 세금계산서 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     권혁진         최초생성
 * @ 2020.11.02     정수진         CSR-2020-0374 조회조건 추가
 * @ 2022.10.06     김성훈         CSR-2022-0203 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class TxTaxInvoiceIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FIST018";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 441;

	private static final int LEN_GUBUN = 1;
	/** 계산서번호 */
	private static final int LEN_INVOICE_NO = 24;
	/** 작성일자 */
	private static final int LEN_WRITE_DT = 8;
	/** 전송일자 */
	private static final int LEN_SEND_DT = 8;
	/** 공급자사업자번호 */
	private static final int LEN_SUPPLIER_BIZ_NO = 12;
	/** 매입자사업자번호 */
	private static final int LEN_BUYER_BIZ_NO = 12;
	/** 매입자명 */
	private static final int LEN_BUYER_NM = 100;
	/** 공급금액 */
	private static final int LEN_SUPPLY_AMT = 15;
	/** 세액금액 */
	private static final int LEN_TAX_AMT = 13;
	/** 계산서유형 */
	private static final int LEN_INVOICE_TYPE_CD = 2;
	/** 국세청승인번호 */
	private static final int LEN_NTS_APRV_NO = 24;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(TxTaxInvoiceVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getInvoiceNo(), LEN_INVOICE_NO);
		rec.putText(vo.getWriteDt(), LEN_WRITE_DT);
		rec.putText(vo.getSendDt(), LEN_SEND_DT);
		rec.putText(vo.getSupplierBizNo(), LEN_SUPPLIER_BIZ_NO);
		rec.putText(vo.getBuyerBizNo(), LEN_BUYER_BIZ_NO);
		rec.putText(vo.getBuyerNm(), LEN_BUYER_NM);
		rec.putNumber(vo.getSupplyAmt(), LEN_SUPPLY_AMT);
		rec.putNumber(vo.getTaxAmt(), LEN_TAX_AMT);
		rec.putText(vo.getInvoiceTypeCd(), LEN_INVOICE_TYPE_CD);
		rec.putText(vo.getNtsAprvNo(), LEN_NTS_APRV_NO);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public TxTaxInvoiceVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		TxTaxInvoiceVO vo = new TxTaxInvoiceVO();
		vo.setInvoiceNo(rec.getText(LEN_INVOICE_NO));
		vo.setWriteDt(rec.getText(LEN_WRITE_DT));
		vo.setSendDt(rec.getText(LEN_SEND_DT));
		vo.setSupplierBizNo(rec.getText(LEN_SUPPLIER_BIZ_NO));
		vo.setBuyerBizNo(rec.getText(LEN_BUYER_BIZ_NO));
		vo.setBuyerNm(rec.getText(LEN_BUYER_NM));
		vo.setSupplyAmt(rec.getNumber(LEN_SUPPLY_AMT));
		vo.setTaxAmt(rec.getNumber(LEN_TAX_AMT));
		vo.setInvoiceTypeCd(rec.getText(LEN_INVOICE_TYPE_CD));
		vo.setNtsAprvNo(rec.getText(LEN_NTS_APRV_NO));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<TxTaxInvoiceVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (TxTaxInvoiceVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<TxTaxInvoiceVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<TxTaxInvoiceVO> list = new ArrayList<TxTaxInvoiceVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				TxTaxInvoiceVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(TxTaxInvoiceVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getSupplyAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<TxTaxInvoiceVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
