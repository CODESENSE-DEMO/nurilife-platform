package kr.co.nurilife.dws.kp.service;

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
 * @Class Name : KpPersistencyIfRecord.java
 * @Description : 유지율지표 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     이정민         최초생성
 * @ 2022.12.03     강민호         CSR-2022-0606 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class KpPersistencyIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "DWSK016";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 412;

	private static final int LEN_GUBUN = 1;
	/** 산출번호 */
	private static final int LEN_PERSIST_NO = 14;
	/** 산출명 */
	private static final int LEN_PERSIST_NM = 100;
	/** 기준년월 */
	private static final int LEN_BASE_YM = 6;
	/** 산출일자 */
	private static final int LEN_BASE_DT = 8;
	/** 회차개월 */
	private static final int LEN_TERM_MM = 3;
	/** 대상건수 */
	private static final int LEN_START_CNT = 9;
	/** 유지건수 */
	private static final int LEN_KEEP_CNT = 9;
	/** 대상보험료금액 */
	private static final int LEN_START_AMT = 15;
	/** 유지보험료금액 */
	private static final int LEN_KEEP_AMT = 15;
	/** 유지율 */
	private static final int LEN_PERSIST_RATE = 10;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(KpPersistencyVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getPersistNo(), LEN_PERSIST_NO);
		rec.putText(vo.getPersistNm(), LEN_PERSIST_NM);
		rec.putText(vo.getBaseYm(), LEN_BASE_YM);
		rec.putText(vo.getBaseDt(), LEN_BASE_DT);
		rec.putNumber(vo.getTermMm(), LEN_TERM_MM);
		rec.putNumber(vo.getStartCnt(), LEN_START_CNT);
		rec.putNumber(vo.getKeepCnt(), LEN_KEEP_CNT);
		rec.putNumber(vo.getStartAmt(), LEN_START_AMT);
		rec.putNumber(vo.getKeepAmt(), LEN_KEEP_AMT);
		rec.putNumber(vo.getPersistRate(), LEN_PERSIST_RATE);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public KpPersistencyVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		KpPersistencyVO vo = new KpPersistencyVO();
		vo.setPersistNo(rec.getText(LEN_PERSIST_NO));
		vo.setPersistNm(rec.getText(LEN_PERSIST_NM));
		vo.setBaseYm(rec.getText(LEN_BASE_YM));
		vo.setBaseDt(rec.getText(LEN_BASE_DT));
		vo.setTermMm(rec.getNumber(LEN_TERM_MM));
		vo.setStartCnt(rec.getNumber(LEN_START_CNT));
		vo.setKeepCnt(rec.getNumber(LEN_KEEP_CNT));
		vo.setStartAmt(rec.getNumber(LEN_START_AMT));
		vo.setKeepAmt(rec.getNumber(LEN_KEEP_AMT));
		vo.setPersistRate(rec.getNumber(LEN_PERSIST_RATE));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<KpPersistencyVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (KpPersistencyVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<KpPersistencyVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<KpPersistencyVO> list = new ArrayList<KpPersistencyVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				KpPersistencyVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(KpPersistencyVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getStartAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<KpPersistencyVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
