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
 * @Class Name : CbCallbackIfRecord.java
 * @Description : 콜백 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     이정민         최초생성
 * @ 2018.01.13     정수진         CSR-2018-0362 상품 개정 반영
 * @ 2021.08.02     조은비         CSR-2021-0645 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CbCallbackIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSC003";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 357;

	private static final int LEN_GUBUN = 1;
	/** 콜백번호 */
	private static final int LEN_CALLBACK_NO = 14;
	/** 요청일자 */
	private static final int LEN_REQ_DT = 8;
	/** 요청시각 */
	private static final int LEN_REQ_TM = 4;
	/** 고객명 */
	private static final int LEN_CUST_NM = 50;
	/** 전화번호 */
	private static final int LEN_TEL_NO = 20;
	/** 희망일자 */
	private static final int LEN_HOPE_DT = 8;
	/** 희망시각 */
	private static final int LEN_HOPE_TM = 4;
	/** 콜백사유 */
	private static final int LEN_REASON_CD = 2;
	/** 시도횟수 */
	private static final int LEN_TRY_CNT = 3;
	/** 상담원ID */
	private static final int LEN_AGENT_ID = 20;
	/** 우선순위 */
	private static final int LEN_PRIORITY_CD = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(CbCallbackVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getCallbackNo(), LEN_CALLBACK_NO);
		rec.putText(vo.getReqDt(), LEN_REQ_DT);
		rec.putText(vo.getReqTm(), LEN_REQ_TM);
		rec.putText(vo.getCustNm(), LEN_CUST_NM);
		rec.putText(vo.getTelNo(), LEN_TEL_NO);
		rec.putText(vo.getHopeDt(), LEN_HOPE_DT);
		rec.putText(vo.getHopeTm(), LEN_HOPE_TM);
		rec.putText(vo.getReasonCd(), LEN_REASON_CD);
		rec.putNumber(vo.getTryCnt(), LEN_TRY_CNT);
		rec.putText(vo.getAgentId(), LEN_AGENT_ID);
		rec.putText(vo.getPriorityCd(), LEN_PRIORITY_CD);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public CbCallbackVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		CbCallbackVO vo = new CbCallbackVO();
		vo.setCallbackNo(rec.getText(LEN_CALLBACK_NO));
		vo.setReqDt(rec.getText(LEN_REQ_DT));
		vo.setReqTm(rec.getText(LEN_REQ_TM));
		vo.setCustNm(rec.getText(LEN_CUST_NM));
		vo.setTelNo(rec.getText(LEN_TEL_NO));
		vo.setHopeDt(rec.getText(LEN_HOPE_DT));
		vo.setHopeTm(rec.getText(LEN_HOPE_TM));
		vo.setReasonCd(rec.getText(LEN_REASON_CD));
		vo.setTryCnt(rec.getNumber(LEN_TRY_CNT));
		vo.setAgentId(rec.getText(LEN_AGENT_ID));
		vo.setPriorityCd(rec.getText(LEN_PRIORITY_CD));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<CbCallbackVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (CbCallbackVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<CbCallbackVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<CbCallbackVO> list = new ArrayList<CbCallbackVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				CbCallbackVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(CbCallbackVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<CbCallbackVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
