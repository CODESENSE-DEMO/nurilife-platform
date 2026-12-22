package kr.co.nurilife.fis.iv.service;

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
 * @Class Name : IvLoanIfRecord.java
 * @Description : 대출자산 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     장혜린         최초생성
 * @ 2013.01.22     신미경         CSR-2013-0794 개인정보 마스킹 적용
 * @ 2013.11.10     임재현         CSR-2013-0886 컬럼 추가에 따른 수정
 * @ 2021.01.09     한승우         CSR-2021-0309 불필요 로그 정리
 * @ 2021.03.05     한승우         CSR-2021-0533 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class IvLoanIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FISI014";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 416;

	private static final int LEN_GUBUN = 1;
	/** 대출번호 */
	private static final int LEN_LOAN_NO = 14;
	/** 차주명 */
	private static final int LEN_BORROWER_NM = 100;
	/** 대출유형 */
	private static final int LEN_LOAN_TYPE_CD = 2;
	/** 실행일자 */
	private static final int LEN_EXEC_DT = 8;
	/** 만기일자 */
	private static final int LEN_EXPIRE_DT = 8;
	/** 대출금액 */
	private static final int LEN_LOAN_AMT = 15;
	/** 잔액금액 */
	private static final int LEN_BALANCE_AMT = 15;
	/** 이율 */
	private static final int LEN_INT_RATE = 10;
	/** 담보금액 */
	private static final int LEN_COLLATERAL_AMT = 15;
	/** 연체일수 */
	private static final int LEN_OVERDUE_DAYS = 5;
	/** 금리재산정여부 */
	private static final int LEN_REFIX_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(IvLoanVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getLoanNo(), LEN_LOAN_NO);
		rec.putText(vo.getBorrowerNm(), LEN_BORROWER_NM);
		rec.putText(vo.getLoanTypeCd(), LEN_LOAN_TYPE_CD);
		rec.putText(vo.getExecDt(), LEN_EXEC_DT);
		rec.putText(vo.getExpireDt(), LEN_EXPIRE_DT);
		rec.putNumber(vo.getLoanAmt(), LEN_LOAN_AMT);
		rec.putNumber(vo.getBalanceAmt(), LEN_BALANCE_AMT);
		rec.putNumber(vo.getIntRate(), LEN_INT_RATE);
		rec.putNumber(vo.getCollateralAmt(), LEN_COLLATERAL_AMT);
		rec.putNumber(vo.getOverdueDays(), LEN_OVERDUE_DAYS);
		rec.putText(vo.getRefixYn(), LEN_REFIX_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public IvLoanVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		IvLoanVO vo = new IvLoanVO();
		vo.setLoanNo(rec.getText(LEN_LOAN_NO));
		vo.setBorrowerNm(rec.getText(LEN_BORROWER_NM));
		vo.setLoanTypeCd(rec.getText(LEN_LOAN_TYPE_CD));
		vo.setExecDt(rec.getText(LEN_EXEC_DT));
		vo.setExpireDt(rec.getText(LEN_EXPIRE_DT));
		vo.setLoanAmt(rec.getNumber(LEN_LOAN_AMT));
		vo.setBalanceAmt(rec.getNumber(LEN_BALANCE_AMT));
		vo.setIntRate(rec.getNumber(LEN_INT_RATE));
		vo.setCollateralAmt(rec.getNumber(LEN_COLLATERAL_AMT));
		vo.setOverdueDays(rec.getNumber(LEN_OVERDUE_DAYS));
		vo.setRefixYn(rec.getText(LEN_REFIX_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<IvLoanVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (IvLoanVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<IvLoanVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<IvLoanVO> list = new ArrayList<IvLoanVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				IvLoanVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(IvLoanVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getLoanAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<IvLoanVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
