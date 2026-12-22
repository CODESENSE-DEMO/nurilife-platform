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
 * @Class Name : CbIvrFlowIfRecord.java
 * @Description : ARS시나리오 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.18     이정민         최초생성
 * @ 2014.06.18     한승우         CSR-2014-0688 페이징 오류 수정
 * @ 2020.03.02     박지영         CSR-2020-0478 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CbIvrFlowIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSC004";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 375;

	private static final int LEN_GUBUN = 1;
	/** 시나리오번호 */
	private static final int LEN_IVR_FLOW_NO = 14;
	/** 시나리오명 */
	private static final int LEN_IVR_FLOW_NM = 100;
	/** 버전 */
	private static final int LEN_VERSION_NO = 10;
	/** 적용시작일자 */
	private static final int LEN_APPLY_START_DT = 8;
	/** 적용종료일자 */
	private static final int LEN_APPLY_END_DT = 8;
	/** 노드수 */
	private static final int LEN_NODE_CNT = 5;
	/** 제한시간초 */
	private static final int LEN_TIMEOUT_SEC = 4;
	/** 최대재시도횟수 */
	private static final int LEN_MAX_RETRY_CNT = 2;
	/** 휴일적용여부 */
	private static final int LEN_HOLIDAY_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(CbIvrFlowVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getIvrFlowNo(), LEN_IVR_FLOW_NO);
		rec.putText(vo.getIvrFlowNm(), LEN_IVR_FLOW_NM);
		rec.putText(vo.getVersionNo(), LEN_VERSION_NO);
		rec.putText(vo.getApplyStartDt(), LEN_APPLY_START_DT);
		rec.putText(vo.getApplyEndDt(), LEN_APPLY_END_DT);
		rec.putNumber(vo.getNodeCnt(), LEN_NODE_CNT);
		rec.putNumber(vo.getTimeoutSec(), LEN_TIMEOUT_SEC);
		rec.putNumber(vo.getMaxRetryCnt(), LEN_MAX_RETRY_CNT);
		rec.putText(vo.getHolidayYn(), LEN_HOLIDAY_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public CbIvrFlowVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		CbIvrFlowVO vo = new CbIvrFlowVO();
		vo.setIvrFlowNo(rec.getText(LEN_IVR_FLOW_NO));
		vo.setIvrFlowNm(rec.getText(LEN_IVR_FLOW_NM));
		vo.setVersionNo(rec.getText(LEN_VERSION_NO));
		vo.setApplyStartDt(rec.getText(LEN_APPLY_START_DT));
		vo.setApplyEndDt(rec.getText(LEN_APPLY_END_DT));
		vo.setNodeCnt(rec.getNumber(LEN_NODE_CNT));
		vo.setTimeoutSec(rec.getNumber(LEN_TIMEOUT_SEC));
		vo.setMaxRetryCnt(rec.getNumber(LEN_MAX_RETRY_CNT));
		vo.setHolidayYn(rec.getText(LEN_HOLIDAY_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<CbIvrFlowVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (CbIvrFlowVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<CbIvrFlowVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<CbIvrFlowVO> list = new ArrayList<CbIvrFlowVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				CbIvrFlowVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(CbIvrFlowVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<CbIvrFlowVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
