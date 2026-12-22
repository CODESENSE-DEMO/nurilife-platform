package kr.co.nurilife.ccs.ct.service;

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
 * @Class Name : CtJobRequestIfRecord.java
 * @Description : 업무의뢰 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     오지은         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CtJobRequestIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSC010";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 488;

	private static final int LEN_GUBUN = 1;
	/** 의뢰번호 */
	private static final int LEN_JOB_REQ_NO = 14;
	/** 의뢰일자 */
	private static final int LEN_REQ_DT = 8;
	/** 의뢰부서 */
	private static final int LEN_REQ_DEPT_CD = 10;
	/** 처리부서 */
	private static final int LEN_PROC_DEPT_CD = 10;
	/** 의뢰제목 */
	private static final int LEN_JOB_REQ_NM = 200;
	/** 업무유형 */
	private static final int LEN_JOB_TYPE_CD = 2;
	/** 처리기한일자 */
	private static final int LEN_DUE_DT = 8;
	/** 완료일자 */
	private static final int LEN_FINISH_DT = 8;
	/** 긴급여부 */
	private static final int LEN_URGENT_YN = 1;
	/** 지연일수 */
	private static final int LEN_DELAY_DAYS = 4;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(CtJobRequestVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getJobReqNo(), LEN_JOB_REQ_NO);
		rec.putText(vo.getReqDt(), LEN_REQ_DT);
		rec.putText(vo.getReqDeptCd(), LEN_REQ_DEPT_CD);
		rec.putText(vo.getProcDeptCd(), LEN_PROC_DEPT_CD);
		rec.putText(vo.getJobReqNm(), LEN_JOB_REQ_NM);
		rec.putText(vo.getJobTypeCd(), LEN_JOB_TYPE_CD);
		rec.putText(vo.getDueDt(), LEN_DUE_DT);
		rec.putText(vo.getFinishDt(), LEN_FINISH_DT);
		rec.putText(vo.getUrgentYn(), LEN_URGENT_YN);
		rec.putNumber(vo.getDelayDays(), LEN_DELAY_DAYS);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public CtJobRequestVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		CtJobRequestVO vo = new CtJobRequestVO();
		vo.setJobReqNo(rec.getText(LEN_JOB_REQ_NO));
		vo.setReqDt(rec.getText(LEN_REQ_DT));
		vo.setReqDeptCd(rec.getText(LEN_REQ_DEPT_CD));
		vo.setProcDeptCd(rec.getText(LEN_PROC_DEPT_CD));
		vo.setJobReqNm(rec.getText(LEN_JOB_REQ_NM));
		vo.setJobTypeCd(rec.getText(LEN_JOB_TYPE_CD));
		vo.setDueDt(rec.getText(LEN_DUE_DT));
		vo.setFinishDt(rec.getText(LEN_FINISH_DT));
		vo.setUrgentYn(rec.getText(LEN_URGENT_YN));
		vo.setDelayDays(rec.getNumber(LEN_DELAY_DAYS));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<CtJobRequestVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (CtJobRequestVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<CtJobRequestVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<CtJobRequestVO> list = new ArrayList<CtJobRequestVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				CtJobRequestVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(CtJobRequestVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<CtJobRequestVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
