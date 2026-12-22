package kr.co.nurilife.ccs.cb.service;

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
 * @Class Name : CbOutCallIfRecord.java
 * @Description : 아웃바운드콜 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     윤태식         최초생성
 * @ 2021.12.06     한승우         CSR-2021-0415 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CbOutCallIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSC002";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 364;

	private static final int LEN_GUBUN = 1;
	/** 발신번호 */
	private static final int LEN_OUT_CALL_NO = 20;
	/** 발신일자 */
	private static final int LEN_CALL_DT = 8;
	/** 캠페인번호 */
	private static final int LEN_CAMP_NO = 14;
	/** 고객번호 */
	private static final int LEN_CUST_NO = 10;
	/** 고객명 */
	private static final int LEN_CUST_NM = 50;
	/** 전화번호 */
	private static final int LEN_TEL_NO = 20;
	/** 시도횟수 */
	private static final int LEN_TRY_CNT = 3;
	/** 통화초 */
	private static final int LEN_TALK_SEC = 5;
	/** 통화결과 */
	private static final int LEN_RESULT_CD = 2;
	/** 재통화예정일자 */
	private static final int LEN_NEXT_CALL_DT = 8;
	/** 발신금지여부 */
	private static final int LEN_DNC_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(CbOutCallVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getOutCallNo(), LEN_OUT_CALL_NO);
		rec.putText(vo.getCallDt(), LEN_CALL_DT);
		rec.putText(vo.getCampNo(), LEN_CAMP_NO);
		rec.putText(vo.getCustNo(), LEN_CUST_NO);
		rec.putText(vo.getCustNm(), LEN_CUST_NM);
		rec.putText(vo.getTelNo(), LEN_TEL_NO);
		rec.putNumber(vo.getTryCnt(), LEN_TRY_CNT);
		rec.putNumber(vo.getTalkSec(), LEN_TALK_SEC);
		rec.putText(vo.getResultCd(), LEN_RESULT_CD);
		rec.putText(vo.getNextCallDt(), LEN_NEXT_CALL_DT);
		rec.putText(vo.getDncYn(), LEN_DNC_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public CbOutCallVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		CbOutCallVO vo = new CbOutCallVO();
		vo.setOutCallNo(rec.getText(LEN_OUT_CALL_NO));
		vo.setCallDt(rec.getText(LEN_CALL_DT));
		vo.setCampNo(rec.getText(LEN_CAMP_NO));
		vo.setCustNo(rec.getText(LEN_CUST_NO));
		vo.setCustNm(rec.getText(LEN_CUST_NM));
		vo.setTelNo(rec.getText(LEN_TEL_NO));
		vo.setTryCnt(rec.getNumber(LEN_TRY_CNT));
		vo.setTalkSec(rec.getNumber(LEN_TALK_SEC));
		vo.setResultCd(rec.getText(LEN_RESULT_CD));
		vo.setNextCallDt(rec.getText(LEN_NEXT_CALL_DT));
		vo.setDncYn(rec.getText(LEN_DNC_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<CbOutCallVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (CbOutCallVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<CbOutCallVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<CbOutCallVO> list = new ArrayList<CbOutCallVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				CbOutCallVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(CbOutCallVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<CbOutCallVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
