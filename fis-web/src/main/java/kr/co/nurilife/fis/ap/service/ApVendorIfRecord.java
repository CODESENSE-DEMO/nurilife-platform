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
 * @Class Name : ApVendorIfRecord.java
 * @Description : 거래처 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     권혁진         최초생성
 * @ 2014.09.24     신미경         CSR-2014-0427 정렬순서 변경
 * @ 2021.03.20     정수진         CSR-2021-0380 검색조건 기본값 변경
 * @ 2022.12.16     강민호         CSR-2022-0888 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ApVendorIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FISA006";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 702;

	private static final int LEN_GUBUN = 1;
	/** 거래처코드 */
	private static final int LEN_VENDOR_CD = 10;
	/** 거래처명 */
	private static final int LEN_VENDOR_NM = 100;
	/** 사업자등록번호 */
	private static final int LEN_BIZ_NO = 12;
	/** 대표자명 */
	private static final int LEN_CEO_NM = 50;
	/** 업태 */
	private static final int LEN_BIZ_TYPE_NM = 50;
	/** 전화번호 */
	private static final int LEN_TEL_NO = 20;
	/** 우편번호 */
	private static final int LEN_ZIP = 6;
	/** 주소 */
	private static final int LEN_ADDR = 200;
	/** 여신한도금액 */
	private static final int LEN_CREDIT_LIMIT_AMT = 15;
	/** 거래시작일 */
	private static final int LEN_CONTRACT_START_DT = 8;
	/** 거래종료일 */
	private static final int LEN_CONTRACT_END_DT = 8;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(ApVendorVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getVendorCd(), LEN_VENDOR_CD);
		rec.putText(vo.getVendorNm(), LEN_VENDOR_NM);
		rec.putText(vo.getBizNo(), LEN_BIZ_NO);
		rec.putText(vo.getCeoNm(), LEN_CEO_NM);
		rec.putText(vo.getBizTypeNm(), LEN_BIZ_TYPE_NM);
		rec.putText(vo.getTelNo(), LEN_TEL_NO);
		rec.putText(vo.getZip(), LEN_ZIP);
		rec.putText(vo.getAddr(), LEN_ADDR);
		rec.putNumber(vo.getCreditLimitAmt(), LEN_CREDIT_LIMIT_AMT);
		rec.putText(vo.getContractStartDt(), LEN_CONTRACT_START_DT);
		rec.putText(vo.getContractEndDt(), LEN_CONTRACT_END_DT);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public ApVendorVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		ApVendorVO vo = new ApVendorVO();
		vo.setVendorCd(rec.getText(LEN_VENDOR_CD));
		vo.setVendorNm(rec.getText(LEN_VENDOR_NM));
		vo.setBizNo(rec.getText(LEN_BIZ_NO));
		vo.setCeoNm(rec.getText(LEN_CEO_NM));
		vo.setBizTypeNm(rec.getText(LEN_BIZ_TYPE_NM));
		vo.setTelNo(rec.getText(LEN_TEL_NO));
		vo.setZip(rec.getText(LEN_ZIP));
		vo.setAddr(rec.getText(LEN_ADDR));
		vo.setCreditLimitAmt(rec.getNumber(LEN_CREDIT_LIMIT_AMT));
		vo.setContractStartDt(rec.getText(LEN_CONTRACT_START_DT));
		vo.setContractEndDt(rec.getText(LEN_CONTRACT_END_DT));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<ApVendorVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (ApVendorVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<ApVendorVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<ApVendorVO> list = new ArrayList<ApVendorVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				ApVendorVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(ApVendorVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getCreditLimitAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<ApVendorVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
