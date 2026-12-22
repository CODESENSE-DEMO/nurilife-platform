package kr.co.nurilife.fis.ap.service;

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
 * @Class Name : ApPayReqIfRecord.java
 * @Description : 지급요청 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     박지영         최초생성
 * @ 2015.06.16     정수진         CSR-2015-0276 신규 상품 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ApPayReqIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FISA005";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 432;

	private static final int LEN_GUBUN = 1;
	/** 지급요청번호 */
	private static final int LEN_PAY_REQ_NO = 14;
	/** 요청일자 */
	private static final int LEN_REQ_DT = 8;
	/** 지급예정일 */
	private static final int LEN_PAY_DUE_DT = 8;
	/** 거래처코드 */
	private static final int LEN_VENDOR_CD = 10;
	/** 거래처명 */
	private static final int LEN_VENDOR_NM = 100;
	/** 은행코드 */
	private static final int LEN_BANK_CD = 3;
	/** 계좌번호 */
	private static final int LEN_ACCT_NO = 20;
	/** 공급가액 */
	private static final int LEN_SUPPLY_AMT = 15;
	/** 부가세액 */
	private static final int LEN_VAT_AMT = 13;
	/** 지급금액 */
	private static final int LEN_PAY_AMT = 15;
	/** 지급유형 */
	private static final int LEN_PAY_TYPE_CD = 2;
	/** 긴급여부 */
	private static final int LEN_URGENT_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(ApPayReqVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getPayReqNo(), LEN_PAY_REQ_NO);
		rec.putText(vo.getReqDt(), LEN_REQ_DT);
		rec.putText(vo.getPayDueDt(), LEN_PAY_DUE_DT);
		rec.putText(vo.getVendorCd(), LEN_VENDOR_CD);
		rec.putText(vo.getVendorNm(), LEN_VENDOR_NM);
		rec.putText(vo.getBankCd(), LEN_BANK_CD);
		rec.putText(vo.getAcctNo(), LEN_ACCT_NO);
		rec.putNumber(vo.getSupplyAmt(), LEN_SUPPLY_AMT);
		rec.putNumber(vo.getVatAmt(), LEN_VAT_AMT);
		rec.putNumber(vo.getPayAmt(), LEN_PAY_AMT);
		rec.putText(vo.getPayTypeCd(), LEN_PAY_TYPE_CD);
		rec.putText(vo.getUrgentYn(), LEN_URGENT_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public ApPayReqVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		ApPayReqVO vo = new ApPayReqVO();
		vo.setPayReqNo(rec.getText(LEN_PAY_REQ_NO));
		vo.setReqDt(rec.getText(LEN_REQ_DT));
		vo.setPayDueDt(rec.getText(LEN_PAY_DUE_DT));
		vo.setVendorCd(rec.getText(LEN_VENDOR_CD));
		vo.setVendorNm(rec.getText(LEN_VENDOR_NM));
		vo.setBankCd(rec.getText(LEN_BANK_CD));
		vo.setAcctNo(rec.getText(LEN_ACCT_NO));
		vo.setSupplyAmt(rec.getNumber(LEN_SUPPLY_AMT));
		vo.setVatAmt(rec.getNumber(LEN_VAT_AMT));
		vo.setPayAmt(rec.getNumber(LEN_PAY_AMT));
		vo.setPayTypeCd(rec.getText(LEN_PAY_TYPE_CD));
		vo.setUrgentYn(rec.getText(LEN_URGENT_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<ApPayReqVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (ApPayReqVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<ApPayReqVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<ApPayReqVO> list = new ArrayList<ApPayReqVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				ApPayReqVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(ApPayReqVO vo) {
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
	public byte[] toFile(List<ApPayReqVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
