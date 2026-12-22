package kr.co.nurilife.cpt.rq.service;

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
 * @Class Name : RqLoanReqIfRecord.java
 * @Description : 보험계약대출신청 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     이정민         최초생성
 * @ 2019.05.07     황보람         CSR-2019-0079 화면 항목 변경
 * @ 2019.11.28     한승우         CSR-2019-0156 조회조건 추가
 * @ 2020.11.10     조은비         CSR-2020-0335 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RqLoanReqIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CPTR008";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 381;

	private static final int LEN_GUBUN = 1;
	/** 대출신청번호 */
	private static final int LEN_LOAN_REQ_NO = 14;
	/** 계약번호 */
	private static final int LEN_CONT_NO = 14;
	/** 회원명 */
	private static final int LEN_MEMBER_NM = 50;
	/** 신청일자 */
	private static final int LEN_REQ_DT = 8;
	/** 대출가능금액 */
	private static final int LEN_LIMIT_AMT = 15;
	/** 신청금액 */
	private static final int LEN_REQ_AMT = 15;
	/** 적용이율 */
	private static final int LEN_INT_RATE = 10;
	/** 입금은행 */
	private static final int LEN_BANK_CD = 3;
	/** 입금계좌번호 */
	private static final int LEN_ACCT_NO = 20;
	/** 지급예정일자 */
	private static final int LEN_EXPECT_PAY_DT = 8;
	/** 자동연장여부 */
	private static final int LEN_REVOLVING_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(RqLoanReqVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getLoanReqNo(), LEN_LOAN_REQ_NO);
		rec.putText(vo.getContNo(), LEN_CONT_NO);
		rec.putText(vo.getMemberNm(), LEN_MEMBER_NM);
		rec.putText(vo.getReqDt(), LEN_REQ_DT);
		rec.putNumber(vo.getLimitAmt(), LEN_LIMIT_AMT);
		rec.putNumber(vo.getReqAmt(), LEN_REQ_AMT);
		rec.putNumber(vo.getIntRate(), LEN_INT_RATE);
		rec.putText(vo.getBankCd(), LEN_BANK_CD);
		rec.putText(vo.getAcctNo(), LEN_ACCT_NO);
		rec.putText(vo.getExpectPayDt(), LEN_EXPECT_PAY_DT);
		rec.putText(vo.getRevolvingYn(), LEN_REVOLVING_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public RqLoanReqVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		RqLoanReqVO vo = new RqLoanReqVO();
		vo.setLoanReqNo(rec.getText(LEN_LOAN_REQ_NO));
		vo.setContNo(rec.getText(LEN_CONT_NO));
		vo.setMemberNm(rec.getText(LEN_MEMBER_NM));
		vo.setReqDt(rec.getText(LEN_REQ_DT));
		vo.setLimitAmt(rec.getNumber(LEN_LIMIT_AMT));
		vo.setReqAmt(rec.getNumber(LEN_REQ_AMT));
		vo.setIntRate(rec.getNumber(LEN_INT_RATE));
		vo.setBankCd(rec.getText(LEN_BANK_CD));
		vo.setAcctNo(rec.getText(LEN_ACCT_NO));
		vo.setExpectPayDt(rec.getText(LEN_EXPECT_PAY_DT));
		vo.setRevolvingYn(rec.getText(LEN_REVOLVING_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<RqLoanReqVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (RqLoanReqVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<RqLoanReqVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<RqLoanReqVO> list = new ArrayList<RqLoanReqVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				RqLoanReqVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(RqLoanReqVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getLimitAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<RqLoanReqVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
