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
 * @Class Name : ArSuspenseIfRecord.java
 * @Description : 가수금 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.10     윤태식         최초생성
 * @ 2013.08.04     이정민         CSR-2013-0582 신규 상품 대응
 * @ 2023.07.13     최동욱         CSR-2023-0509 페이징 오류 수정
 * @ 2024.05.20     임재현         CSR-2024-0370 페이징 오류 수정
 * @ 2024.12.02     김성훈         CSR-2024-0242 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ArSuspenseIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FISA009";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 353;

	private static final int LEN_GUBUN = 1;
	/** 가수번호 */
	private static final int LEN_SUSP_NO = 14;
	/** 입금일자 */
	private static final int LEN_DEPOSIT_DT = 8;
	/** 은행코드 */
	private static final int LEN_BANK_CD = 3;
	/** 입금자명 */
	private static final int LEN_DEPOSITOR_NM = 50;
	/** 입금금액 */
	private static final int LEN_DEPOSIT_AMT = 15;
	/** 정리금액 */
	private static final int LEN_CLEAR_AMT = 15;
	/** 정리기한일자 */
	private static final int LEN_CLEAR_DUE_DT = 8;
	/** 가수유형 */
	private static final int LEN_SUSP_TYPE_CD = 2;
	/** 추정계약번호 */
	private static final int LEN_CONT_NO = 14;
	/** 자동매칭여부 */
	private static final int LEN_AUTO_MATCH_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(ArSuspenseVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getSuspNo(), LEN_SUSP_NO);
		rec.putText(vo.getDepositDt(), LEN_DEPOSIT_DT);
		rec.putText(vo.getBankCd(), LEN_BANK_CD);
		rec.putText(vo.getDepositorNm(), LEN_DEPOSITOR_NM);
		rec.putNumber(vo.getDepositAmt(), LEN_DEPOSIT_AMT);
		rec.putNumber(vo.getClearAmt(), LEN_CLEAR_AMT);
		rec.putText(vo.getClearDueDt(), LEN_CLEAR_DUE_DT);
		rec.putText(vo.getSuspTypeCd(), LEN_SUSP_TYPE_CD);
		rec.putText(vo.getContNo(), LEN_CONT_NO);
		rec.putText(vo.getAutoMatchYn(), LEN_AUTO_MATCH_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public ArSuspenseVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		ArSuspenseVO vo = new ArSuspenseVO();
		vo.setSuspNo(rec.getText(LEN_SUSP_NO));
		vo.setDepositDt(rec.getText(LEN_DEPOSIT_DT));
		vo.setBankCd(rec.getText(LEN_BANK_CD));
		vo.setDepositorNm(rec.getText(LEN_DEPOSITOR_NM));
		vo.setDepositAmt(rec.getNumber(LEN_DEPOSIT_AMT));
		vo.setClearAmt(rec.getNumber(LEN_CLEAR_AMT));
		vo.setClearDueDt(rec.getText(LEN_CLEAR_DUE_DT));
		vo.setSuspTypeCd(rec.getText(LEN_SUSP_TYPE_CD));
		vo.setContNo(rec.getText(LEN_CONT_NO));
		vo.setAutoMatchYn(rec.getText(LEN_AUTO_MATCH_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<ArSuspenseVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (ArSuspenseVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<ArSuspenseVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<ArSuspenseVO> list = new ArrayList<ArSuspenseVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				ArSuspenseVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(ArSuspenseVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getDepositAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<ArSuspenseVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
