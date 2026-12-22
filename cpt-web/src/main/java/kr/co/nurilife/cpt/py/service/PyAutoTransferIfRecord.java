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
 * @Class Name : PyAutoTransferIfRecord.java
 * @Description : 자동이체신청 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     정수진         최초생성
 * @ 2022.02.10     장혜린         CSR-2022-0744 불필요 로그 정리
 * @ 2022.04.01     한승우         CSR-2022-0323 예외처리 보완
 * @ 2024.05.01     박지영         CSR-2024-0704 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PyAutoTransferIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CPTP013";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 345;

	private static final int LEN_GUBUN = 1;
	/** 이체신청번호 */
	private static final int LEN_AUTO_TRANSFER_NO = 14;
	/** 계약번호 */
	private static final int LEN_CONT_NO = 14;
	/** 예금주명 */
	private static final int LEN_DEPOSITOR_NM = 50;
	/** 은행코드 */
	private static final int LEN_BANK_CD = 3;
	/** 계좌번호 */
	private static final int LEN_ACCT_NO = 20;
	/** 이체일 */
	private static final int LEN_TRANSFER_DAY = 2;
	/** 신청일자 */
	private static final int LEN_REQ_DT = 8;
	/** 적용일자 */
	private static final int LEN_APPLY_DT = 8;
	/** 동의자료등록여부 */
	private static final int LEN_AGREE_FILE_YN = 1;
	/** 등록결과 */
	private static final int LEN_RESULT_CD = 2;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(PyAutoTransferVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getAutoTransferNo(), LEN_AUTO_TRANSFER_NO);
		rec.putText(vo.getContNo(), LEN_CONT_NO);
		rec.putText(vo.getDepositorNm(), LEN_DEPOSITOR_NM);
		rec.putText(vo.getBankCd(), LEN_BANK_CD);
		rec.putText(vo.getAcctNo(), LEN_ACCT_NO);
		rec.putNumber(vo.getTransferDay(), LEN_TRANSFER_DAY);
		rec.putText(vo.getReqDt(), LEN_REQ_DT);
		rec.putText(vo.getApplyDt(), LEN_APPLY_DT);
		rec.putText(vo.getAgreeFileYn(), LEN_AGREE_FILE_YN);
		rec.putText(vo.getResultCd(), LEN_RESULT_CD);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public PyAutoTransferVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		PyAutoTransferVO vo = new PyAutoTransferVO();
		vo.setAutoTransferNo(rec.getText(LEN_AUTO_TRANSFER_NO));
		vo.setContNo(rec.getText(LEN_CONT_NO));
		vo.setDepositorNm(rec.getText(LEN_DEPOSITOR_NM));
		vo.setBankCd(rec.getText(LEN_BANK_CD));
		vo.setAcctNo(rec.getText(LEN_ACCT_NO));
		vo.setTransferDay(rec.getNumber(LEN_TRANSFER_DAY));
		vo.setReqDt(rec.getText(LEN_REQ_DT));
		vo.setApplyDt(rec.getText(LEN_APPLY_DT));
		vo.setAgreeFileYn(rec.getText(LEN_AGREE_FILE_YN));
		vo.setResultCd(rec.getText(LEN_RESULT_CD));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<PyAutoTransferVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (PyAutoTransferVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<PyAutoTransferVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<PyAutoTransferVO> list = new ArrayList<PyAutoTransferVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				PyAutoTransferVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(PyAutoTransferVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<PyAutoTransferVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
