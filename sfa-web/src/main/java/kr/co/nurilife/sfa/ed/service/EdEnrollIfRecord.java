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
 * @Class Name : EdEnrollIfRecord.java
 * @Description : 수강신청 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     황보람         최초생성
 * @ 2016.04.08     신미경         CSR-2016-0330 권한 체크 추가
 * @ 2016.09.15     박지영         CSR-2016-0691 신규 상품 대응
 * @ 2024.04.01     정수진         CSR-2024-0034 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class EdEnrollIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAE016";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 359;

	private static final int LEN_GUBUN = 1;
	/** 수강번호 */
	private static final int LEN_ENROLL_NO = 14;
	/** 과정번호 */
	private static final int LEN_COURSE_NO = 14;
	/** 설계사코드 */
	private static final int LEN_AGENT_CD = 8;
	/** 설계사명 */
	private static final int LEN_AGENT_NM = 50;
	/** 신청일자 */
	private static final int LEN_APPLY_DT = 8;
	/** 출석률 */
	private static final int LEN_ATTEND_RATE = 10;
	/** 평가점수 */
	private static final int LEN_SCORE = 3;
	/** 수료여부 */
	private static final int LEN_PASS_YN = 1;
	/** 수료증번호 */
	private static final int LEN_CERT_NO = 20;
	/** 수료일자 */
	private static final int LEN_FINISH_DT = 8;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(EdEnrollVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getEnrollNo(), LEN_ENROLL_NO);
		rec.putText(vo.getCourseNo(), LEN_COURSE_NO);
		rec.putText(vo.getAgentCd(), LEN_AGENT_CD);
		rec.putText(vo.getAgentNm(), LEN_AGENT_NM);
		rec.putText(vo.getApplyDt(), LEN_APPLY_DT);
		rec.putNumber(vo.getAttendRate(), LEN_ATTEND_RATE);
		rec.putNumber(vo.getScore(), LEN_SCORE);
		rec.putText(vo.getPassYn(), LEN_PASS_YN);
		rec.putText(vo.getCertNo(), LEN_CERT_NO);
		rec.putText(vo.getFinishDt(), LEN_FINISH_DT);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public EdEnrollVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		EdEnrollVO vo = new EdEnrollVO();
		vo.setEnrollNo(rec.getText(LEN_ENROLL_NO));
		vo.setCourseNo(rec.getText(LEN_COURSE_NO));
		vo.setAgentCd(rec.getText(LEN_AGENT_CD));
		vo.setAgentNm(rec.getText(LEN_AGENT_NM));
		vo.setApplyDt(rec.getText(LEN_APPLY_DT));
		vo.setAttendRate(rec.getNumber(LEN_ATTEND_RATE));
		vo.setScore(rec.getNumber(LEN_SCORE));
		vo.setPassYn(rec.getText(LEN_PASS_YN));
		vo.setCertNo(rec.getText(LEN_CERT_NO));
		vo.setFinishDt(rec.getText(LEN_FINISH_DT));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<EdEnrollVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (EdEnrollVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<EdEnrollVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<EdEnrollVO> list = new ArrayList<EdEnrollVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				EdEnrollVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(EdEnrollVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<EdEnrollVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
