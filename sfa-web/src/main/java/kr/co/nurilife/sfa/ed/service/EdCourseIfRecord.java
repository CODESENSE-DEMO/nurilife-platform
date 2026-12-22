package kr.co.nurilife.sfa.ed.service;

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
 * @Class Name : EdCourseIfRecord.java
 * @Description : 교육과정 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     이정민         최초생성
 * @ 2018.11.18     한승우         CSR-2018-0148 금감원 지적사항 반영
 * @ 2020.04.08     장혜린         CSR-2020-0479 예외처리 보완
 * @ 2020.04.17     최동욱         CSR-2020-0740 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class EdCourseIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAE015";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 430;

	private static final int LEN_GUBUN = 1;
	/** 과정번호 */
	private static final int LEN_COURSE_NO = 14;
	/** 과정명 */
	private static final int LEN_COURSE_NM = 100;
	/** 과정유형 */
	private static final int LEN_COURSE_TYPE_CD = 2;
	/** 시작일자 */
	private static final int LEN_START_DT = 8;
	/** 종료일자 */
	private static final int LEN_END_DT = 8;
	/** 교육시간 */
	private static final int LEN_EDU_HOUR = 4;
	/** 정원수 */
	private static final int LEN_CAPACITY_CNT = 5;
	/** 신청자수 */
	private static final int LEN_APPLY_CNT = 5;
	/** 강사명 */
	private static final int LEN_LECTURER_NM = 50;
	/** 교육비금액 */
	private static final int LEN_COST_AMT = 10;
	/** 법정교육여부 */
	private static final int LEN_LEGAL_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(EdCourseVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getCourseNo(), LEN_COURSE_NO);
		rec.putText(vo.getCourseNm(), LEN_COURSE_NM);
		rec.putText(vo.getCourseTypeCd(), LEN_COURSE_TYPE_CD);
		rec.putText(vo.getStartDt(), LEN_START_DT);
		rec.putText(vo.getEndDt(), LEN_END_DT);
		rec.putNumber(vo.getEduHour(), LEN_EDU_HOUR);
		rec.putNumber(vo.getCapacityCnt(), LEN_CAPACITY_CNT);
		rec.putNumber(vo.getApplyCnt(), LEN_APPLY_CNT);
		rec.putText(vo.getLecturerNm(), LEN_LECTURER_NM);
		rec.putNumber(vo.getCostAmt(), LEN_COST_AMT);
		rec.putText(vo.getLegalYn(), LEN_LEGAL_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public EdCourseVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		EdCourseVO vo = new EdCourseVO();
		vo.setCourseNo(rec.getText(LEN_COURSE_NO));
		vo.setCourseNm(rec.getText(LEN_COURSE_NM));
		vo.setCourseTypeCd(rec.getText(LEN_COURSE_TYPE_CD));
		vo.setStartDt(rec.getText(LEN_START_DT));
		vo.setEndDt(rec.getText(LEN_END_DT));
		vo.setEduHour(rec.getNumber(LEN_EDU_HOUR));
		vo.setCapacityCnt(rec.getNumber(LEN_CAPACITY_CNT));
		vo.setApplyCnt(rec.getNumber(LEN_APPLY_CNT));
		vo.setLecturerNm(rec.getText(LEN_LECTURER_NM));
		vo.setCostAmt(rec.getNumber(LEN_COST_AMT));
		vo.setLegalYn(rec.getText(LEN_LEGAL_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<EdCourseVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (EdCourseVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<EdCourseVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<EdCourseVO> list = new ArrayList<EdCourseVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				EdCourseVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(EdCourseVO vo) {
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
	public byte[] toFile(List<EdCourseVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
