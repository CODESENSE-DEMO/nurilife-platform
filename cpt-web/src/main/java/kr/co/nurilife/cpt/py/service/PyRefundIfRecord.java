package kr.co.nurilife.cpt.py.service;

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
 * @Class Name : PyRefundIfRecord.java
 * @Description : 환급금지급 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.16     정수진         최초생성
 * @ 2020.06.07     김성훈         CSR-2020-0024 조회조건 추가
 * @ 2021.02.11     정수진         CSR-2021-0547 차세대 전환 대응
 * @ 2022.01.19     최동욱         CSR-2022-0291 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PyRefundIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CPTP014";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 375;

	private static final int LEN_GUBUN = 1;
	/** 환급번호 */
	private static final int LEN_REFUND_NO = 14;
	/** 계약번호 */
	private static final int LEN_CONT_NO = 14;
	/** 회원명 */
	private static final int LEN_MEMBER_NM = 50;
	/** 환급유형 */
	private static final int LEN_REFUND_TYPE_CD = 2;
	/** 발생일자 */
	private static final int LEN_OCCUR_DT = 8;
	/** 지급일자 */
	private static final int LEN_PAY_DT = 8;
	/** 환급금액 */
	private static final int LEN_REFUND_AMT = 13;
	/** 이자금액 */
	private static final int LEN_INTEREST_AMT = 10;
	/** 세금금액 */
	private static final int LEN_TAX_AMT = 10;
	/** 은행코드 */
	private static final int LEN_BANK_CD = 3;
	/** 계좌번호 */
	private static final int LEN_ACCT_NO = 20;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(PyRefundVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getRefundNo(), LEN_REFUND_NO);
		rec.putText(vo.getContNo(), LEN_CONT_NO);
		rec.putText(vo.getMemberNm(), LEN_MEMBER_NM);
		rec.putText(vo.getRefundTypeCd(), LEN_REFUND_TYPE_CD);
		rec.putText(vo.getOccurDt(), LEN_OCCUR_DT);
		rec.putText(vo.getPayDt(), LEN_PAY_DT);
		rec.putNumber(vo.getRefundAmt(), LEN_REFUND_AMT);
		rec.putNumber(vo.getInterestAmt(), LEN_INTEREST_AMT);
		rec.putNumber(vo.getTaxAmt(), LEN_TAX_AMT);
		rec.putText(vo.getBankCd(), LEN_BANK_CD);
		rec.putText(vo.getAcctNo(), LEN_ACCT_NO);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public PyRefundVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		PyRefundVO vo = new PyRefundVO();
		vo.setRefundNo(rec.getText(LEN_REFUND_NO));
		vo.setContNo(rec.getText(LEN_CONT_NO));
		vo.setMemberNm(rec.getText(LEN_MEMBER_NM));
		vo.setRefundTypeCd(rec.getText(LEN_REFUND_TYPE_CD));
		vo.setOccurDt(rec.getText(LEN_OCCUR_DT));
		vo.setPayDt(rec.getText(LEN_PAY_DT));
		vo.setRefundAmt(rec.getNumber(LEN_REFUND_AMT));
		vo.setInterestAmt(rec.getNumber(LEN_INTEREST_AMT));
		vo.setTaxAmt(rec.getNumber(LEN_TAX_AMT));
		vo.setBankCd(rec.getText(LEN_BANK_CD));
		vo.setAcctNo(rec.getText(LEN_ACCT_NO));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<PyRefundVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (PyRefundVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<PyRefundVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<PyRefundVO> list = new ArrayList<PyRefundVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				PyRefundVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(PyRefundVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getRefundAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<PyRefundVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
