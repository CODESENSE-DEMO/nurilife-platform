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
 * @Class Name : ApTransferFileIfRecord.java
 * @Description : 이체파일 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.02     신미경         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class ApTransferFileIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FISA007";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 406;

	private static final int LEN_GUBUN = 1;
	/** 이체번호 */
	private static final int LEN_TRANSFER_NO = 14;
	/** 이체일자 */
	private static final int LEN_TRANSFER_DT = 8;
	/** 은행코드 */
	private static final int LEN_BANK_CD = 3;
	/** 파일명 */
	private static final int LEN_FILE_NM = 100;
	/** 총건수 */
	private static final int LEN_TOT_CNT = 9;
	/** 총금액 */
	private static final int LEN_TOT_AMT = 15;
	/** 정상건수 */
	private static final int LEN_NORM_CNT = 9;
	/** 정상금액 */
	private static final int LEN_NORM_AMT = 15;
	/** 불능건수 */
	private static final int LEN_ERR_CNT = 9;
	/** 전송여부 */
	private static final int LEN_SEND_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(ApTransferFileVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getTransferNo(), LEN_TRANSFER_NO);
		rec.putText(vo.getTransferDt(), LEN_TRANSFER_DT);
		rec.putText(vo.getBankCd(), LEN_BANK_CD);
		rec.putText(vo.getFileNm(), LEN_FILE_NM);
		rec.putNumber(vo.getTotCnt(), LEN_TOT_CNT);
		rec.putNumber(vo.getTotAmt(), LEN_TOT_AMT);
		rec.putNumber(vo.getNormCnt(), LEN_NORM_CNT);
		rec.putNumber(vo.getNormAmt(), LEN_NORM_AMT);
		rec.putNumber(vo.getErrCnt(), LEN_ERR_CNT);
		rec.putText(vo.getSendYn(), LEN_SEND_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public ApTransferFileVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		ApTransferFileVO vo = new ApTransferFileVO();
		vo.setTransferNo(rec.getText(LEN_TRANSFER_NO));
		vo.setTransferDt(rec.getText(LEN_TRANSFER_DT));
		vo.setBankCd(rec.getText(LEN_BANK_CD));
		vo.setFileNm(rec.getText(LEN_FILE_NM));
		vo.setTotCnt(rec.getNumber(LEN_TOT_CNT));
		vo.setTotAmt(rec.getNumber(LEN_TOT_AMT));
		vo.setNormCnt(rec.getNumber(LEN_NORM_CNT));
		vo.setNormAmt(rec.getNumber(LEN_NORM_AMT));
		vo.setErrCnt(rec.getNumber(LEN_ERR_CNT));
		vo.setSendYn(rec.getText(LEN_SEND_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<ApTransferFileVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (ApTransferFileVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<ApTransferFileVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<ApTransferFileVO> list = new ArrayList<ApTransferFileVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				ApTransferFileVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(ApTransferFileVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getTotAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<ApTransferFileVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
