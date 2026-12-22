package kr.co.nurilife.fis.rs.service;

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
 * @Class Name : RsIbnrIfRecord.java
 * @Description : 미보고발생손해액 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     정수진         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RsIbnrIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FISR016";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 308;

	private static final int LEN_GUBUN = 1;
	/** 산출번호 */
	private static final int LEN_IBNR_NO = 14;
	/** 기준일자 */
	private static final int LEN_BASE_DT = 8;
	/** 담보유형 */
	private static final int LEN_COVER_TYPE_CD = 2;
	/** 사고연도 */
	private static final int LEN_ACCIDENT_YY = 4;
	/** 지급보험금액 */
	private static final int LEN_PAID_AMT = 15;
	/** 개별추산금액 */
	private static final int LEN_CASE_RESERVE_AMT = 15;
	/** 미보고금액 */
	private static final int LEN_IBNR_AMT = 15;
	/** 진전계수 */
	private static final int LEN_DEV_FACTOR = 10;
	/** 산출방법 */
	private static final int LEN_METHOD_CD = 2;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(RsIbnrVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getIbnrNo(), LEN_IBNR_NO);
		rec.putText(vo.getBaseDt(), LEN_BASE_DT);
		rec.putText(vo.getCoverTypeCd(), LEN_COVER_TYPE_CD);
		rec.putText(vo.getAccidentYy(), LEN_ACCIDENT_YY);
		rec.putNumber(vo.getPaidAmt(), LEN_PAID_AMT);
		rec.putNumber(vo.getCaseReserveAmt(), LEN_CASE_RESERVE_AMT);
		rec.putNumber(vo.getIbnrAmt(), LEN_IBNR_AMT);
		rec.putNumber(vo.getDevFactor(), LEN_DEV_FACTOR);
		rec.putText(vo.getMethodCd(), LEN_METHOD_CD);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public RsIbnrVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		RsIbnrVO vo = new RsIbnrVO();
		vo.setIbnrNo(rec.getText(LEN_IBNR_NO));
		vo.setBaseDt(rec.getText(LEN_BASE_DT));
		vo.setCoverTypeCd(rec.getText(LEN_COVER_TYPE_CD));
		vo.setAccidentYy(rec.getText(LEN_ACCIDENT_YY));
		vo.setPaidAmt(rec.getNumber(LEN_PAID_AMT));
		vo.setCaseReserveAmt(rec.getNumber(LEN_CASE_RESERVE_AMT));
		vo.setIbnrAmt(rec.getNumber(LEN_IBNR_AMT));
		vo.setDevFactor(rec.getNumber(LEN_DEV_FACTOR));
		vo.setMethodCd(rec.getText(LEN_METHOD_CD));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<RsIbnrVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (RsIbnrVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<RsIbnrVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<RsIbnrVO> list = new ArrayList<RsIbnrVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				RsIbnrVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(RsIbnrVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getPaidAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<RsIbnrVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
