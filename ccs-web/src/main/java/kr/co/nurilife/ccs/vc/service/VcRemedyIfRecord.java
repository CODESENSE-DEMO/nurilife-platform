package kr.co.nurilife.ccs.vc.service;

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
 * @Class Name : VcRemedyIfRecord.java
 * @Description : 개선과제 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.23     임재현         최초생성
 * @ 2014.02.10     정수진         CSR-2014-0844 불필요 로그 정리
 * @ 2021.08.26     오지은         CSR-2021-0394 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class VcRemedyIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSV008";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 501;

	private static final int LEN_GUBUN = 1;
	/** 과제번호 */
	private static final int LEN_REMEDY_NO = 14;
	/** 과제명 */
	private static final int LEN_REMEDY_NM = 200;
	/** 담당부서 */
	private static final int LEN_DEPT_CD = 10;
	/** 계획시작일자 */
	private static final int LEN_PLAN_START_DT = 8;
	/** 계획종료일자 */
	private static final int LEN_PLAN_END_DT = 8;
	/** 진척률 */
	private static final int LEN_PROGRESS_RATE = 10;
	/** 소요비용금액 */
	private static final int LEN_COST_AMT = 13;
	/** 기대효과금액 */
	private static final int LEN_EFFECT_AMT = 13;
	/** 중요도 */
	private static final int LEN_GRADE_CD = 1;
	/** 경영진보고여부 */
	private static final int LEN_REPORT_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(VcRemedyVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getRemedyNo(), LEN_REMEDY_NO);
		rec.putText(vo.getRemedyNm(), LEN_REMEDY_NM);
		rec.putText(vo.getDeptCd(), LEN_DEPT_CD);
		rec.putText(vo.getPlanStartDt(), LEN_PLAN_START_DT);
		rec.putText(vo.getPlanEndDt(), LEN_PLAN_END_DT);
		rec.putNumber(vo.getProgressRate(), LEN_PROGRESS_RATE);
		rec.putNumber(vo.getCostAmt(), LEN_COST_AMT);
		rec.putNumber(vo.getEffectAmt(), LEN_EFFECT_AMT);
		rec.putText(vo.getGradeCd(), LEN_GRADE_CD);
		rec.putText(vo.getReportYn(), LEN_REPORT_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public VcRemedyVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		VcRemedyVO vo = new VcRemedyVO();
		vo.setRemedyNo(rec.getText(LEN_REMEDY_NO));
		vo.setRemedyNm(rec.getText(LEN_REMEDY_NM));
		vo.setDeptCd(rec.getText(LEN_DEPT_CD));
		vo.setPlanStartDt(rec.getText(LEN_PLAN_START_DT));
		vo.setPlanEndDt(rec.getText(LEN_PLAN_END_DT));
		vo.setProgressRate(rec.getNumber(LEN_PROGRESS_RATE));
		vo.setCostAmt(rec.getNumber(LEN_COST_AMT));
		vo.setEffectAmt(rec.getNumber(LEN_EFFECT_AMT));
		vo.setGradeCd(rec.getText(LEN_GRADE_CD));
		vo.setReportYn(rec.getText(LEN_REPORT_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<VcRemedyVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (VcRemedyVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<VcRemedyVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<VcRemedyVO> list = new ArrayList<VcRemedyVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				VcRemedyVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(VcRemedyVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getCostAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<VcRemedyVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
