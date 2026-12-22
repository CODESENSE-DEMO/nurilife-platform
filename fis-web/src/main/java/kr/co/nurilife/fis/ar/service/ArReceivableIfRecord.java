package kr.co.nurilife.fis.ar.service;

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
 * @Class Name : ArReceivableIfRecord.java
 * @Description : 미수채권 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     정수진         최초생성
 * @ 2013.01.03     윤태식         CSR-2013-0562 예외처리 보완
 * @ 2019.03.24     정수진         CSR-2019-0855 예외처리 보완
 * @ 2022.11.01     장혜린         CSR-2022-0524 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ArReceivableIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FISA008";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 410;

	private static final int LEN_GUBUN = 1;
	/** 채권번호 */
	private static final int LEN_RECV_NO = 14;
	/** 발생일자 */
	private static final int LEN_OCCUR_DT = 8;
	/** 만기일자 */
	private static final int LEN_DUE_DT = 8;
	/** 채무자코드 */
	private static final int LEN_DEBTOR_CD = 10;
	/** 채무자명 */
	private static final int LEN_DEBTOR_NM = 100;
	/** 채권유형 */
	private static final int LEN_RECV_TYPE_CD = 2;
	/** 원금금액 */
	private static final int LEN_PRINCIPAL_AMT = 15;
	/** 이자금액 */
	private static final int LEN_INTEREST_AMT = 13;
	/** 회수금액 */
	private static final int LEN_COLLECT_AMT = 15;
	/** 부실채권여부 */
	private static final int LEN_BAD_DEBT_YN = 1;
	/** 보증여부 */
	private static final int LEN_GUARANTEE_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(ArReceivableVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getRecvNo(), LEN_RECV_NO);
		rec.putText(vo.getOccurDt(), LEN_OCCUR_DT);
		rec.putText(vo.getDueDt(), LEN_DUE_DT);
		rec.putText(vo.getDebtorCd(), LEN_DEBTOR_CD);
		rec.putText(vo.getDebtorNm(), LEN_DEBTOR_NM);
		rec.putText(vo.getRecvTypeCd(), LEN_RECV_TYPE_CD);
		rec.putNumber(vo.getPrincipalAmt(), LEN_PRINCIPAL_AMT);
		rec.putNumber(vo.getInterestAmt(), LEN_INTEREST_AMT);
		rec.putNumber(vo.getCollectAmt(), LEN_COLLECT_AMT);
		rec.putText(vo.getBadDebtYn(), LEN_BAD_DEBT_YN);
		rec.putText(vo.getGuaranteeYn(), LEN_GUARANTEE_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public ArReceivableVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		ArReceivableVO vo = new ArReceivableVO();
		vo.setRecvNo(rec.getText(LEN_RECV_NO));
		vo.setOccurDt(rec.getText(LEN_OCCUR_DT));
		vo.setDueDt(rec.getText(LEN_DUE_DT));
		vo.setDebtorCd(rec.getText(LEN_DEBTOR_CD));
		vo.setDebtorNm(rec.getText(LEN_DEBTOR_NM));
		vo.setRecvTypeCd(rec.getText(LEN_RECV_TYPE_CD));
		vo.setPrincipalAmt(rec.getNumber(LEN_PRINCIPAL_AMT));
		vo.setInterestAmt(rec.getNumber(LEN_INTEREST_AMT));
		vo.setCollectAmt(rec.getNumber(LEN_COLLECT_AMT));
		vo.setBadDebtYn(rec.getText(LEN_BAD_DEBT_YN));
		vo.setGuaranteeYn(rec.getText(LEN_GUARANTEE_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<ArReceivableVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (ArReceivableVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<ArReceivableVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<ArReceivableVO> list = new ArrayList<ArReceivableVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				ArReceivableVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(ArReceivableVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getPrincipalAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<ArReceivableVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
