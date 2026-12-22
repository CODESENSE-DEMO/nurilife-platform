package kr.co.nurilife.sfa.ld.service;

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
 * @Class Name : LdDbPurchaseIfRecord.java
 * @Description : DB구매 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.17     서준호         최초생성
 * @ 2019.01.19     정수진         CSR-2019-0701 금감원 지적사항 반영
 * @ 2021.06.23     신미경         CSR-2021-0671 페이징 오류 수정
 * @ 2021.08.18     정수진         CSR-2021-0389 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class LdDbPurchaseIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAL003";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 396;

	private static final int LEN_GUBUN = 1;
	/** 구매번호 */
	private static final int LEN_PURCHASE_NO = 14;
	/** 공급업체명 */
	private static final int LEN_SUPPLIER_NM = 100;
	/** 구매일자 */
	private static final int LEN_PURCHASE_DT = 8;
	/** DB유형 */
	private static final int LEN_DB_TYPE_CD = 2;
	/** 구매건수 */
	private static final int LEN_PURCHASE_CNT = 9;
	/** 유효건수 */
	private static final int LEN_VALID_CNT = 9;
	/** 건당단가 */
	private static final int LEN_UNIT_PRICE = 9;
	/** 구매금액 */
	private static final int LEN_PURCHASE_AMT = 13;
	/** 사용만료일자 */
	private static final int LEN_EXPIRE_DT = 8;
	/** 반품여부 */
	private static final int LEN_RETURN_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(LdDbPurchaseVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getPurchaseNo(), LEN_PURCHASE_NO);
		rec.putText(vo.getSupplierNm(), LEN_SUPPLIER_NM);
		rec.putText(vo.getPurchaseDt(), LEN_PURCHASE_DT);
		rec.putText(vo.getDbTypeCd(), LEN_DB_TYPE_CD);
		rec.putNumber(vo.getPurchaseCnt(), LEN_PURCHASE_CNT);
		rec.putNumber(vo.getValidCnt(), LEN_VALID_CNT);
		rec.putNumber(vo.getUnitPrice(), LEN_UNIT_PRICE);
		rec.putNumber(vo.getPurchaseAmt(), LEN_PURCHASE_AMT);
		rec.putText(vo.getExpireDt(), LEN_EXPIRE_DT);
		rec.putText(vo.getReturnYn(), LEN_RETURN_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public LdDbPurchaseVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		LdDbPurchaseVO vo = new LdDbPurchaseVO();
		vo.setPurchaseNo(rec.getText(LEN_PURCHASE_NO));
		vo.setSupplierNm(rec.getText(LEN_SUPPLIER_NM));
		vo.setPurchaseDt(rec.getText(LEN_PURCHASE_DT));
		vo.setDbTypeCd(rec.getText(LEN_DB_TYPE_CD));
		vo.setPurchaseCnt(rec.getNumber(LEN_PURCHASE_CNT));
		vo.setValidCnt(rec.getNumber(LEN_VALID_CNT));
		vo.setUnitPrice(rec.getNumber(LEN_UNIT_PRICE));
		vo.setPurchaseAmt(rec.getNumber(LEN_PURCHASE_AMT));
		vo.setExpireDt(rec.getText(LEN_EXPIRE_DT));
		vo.setReturnYn(rec.getText(LEN_RETURN_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<LdDbPurchaseVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (LdDbPurchaseVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<LdDbPurchaseVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<LdDbPurchaseVO> list = new ArrayList<LdDbPurchaseVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				LdDbPurchaseVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(LdDbPurchaseVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getPurchaseAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<LdDbPurchaseVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
