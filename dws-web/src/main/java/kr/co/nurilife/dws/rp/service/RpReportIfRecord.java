package kr.co.nurilife.dws.rp.service;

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
 * @Class Name : RpReportIfRecord.java
 * @Description : 정형보고서 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.25     권혁진         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RpReportIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "DWSR011";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 674;

	private static final int LEN_GUBUN = 1;
	/** 보고서번호 */
	private static final int LEN_REPORT_NO = 14;
	/** 보고서명 */
	private static final int LEN_REPORT_NM = 200;
	/** 보고서유형 */
	private static final int LEN_REPORT_TYPE_CD = 2;
	/** 주관부서 */
	private static final int LEN_OWNER_DEPT_CD = 10;
	/** 발행주기 */
	private static final int LEN_CYCLE_CD = 2;
	/** 발행일자 */
	private static final int LEN_PUBLISH_DT = 8;
	/** 페이지수 */
	private static final int LEN_PAGE_CNT = 5;
	/** 조회수 */
	private static final int LEN_VIEW_CNT = 9;
	/** 서식경로명 */
	private static final int LEN_TEMPLATE_PATH_NM = 200;
	/** 대외비여부 */
	private static final int LEN_SECURITY_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(RpReportVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getReportNo(), LEN_REPORT_NO);
		rec.putText(vo.getReportNm(), LEN_REPORT_NM);
		rec.putText(vo.getReportTypeCd(), LEN_REPORT_TYPE_CD);
		rec.putText(vo.getOwnerDeptCd(), LEN_OWNER_DEPT_CD);
		rec.putText(vo.getCycleCd(), LEN_CYCLE_CD);
		rec.putText(vo.getPublishDt(), LEN_PUBLISH_DT);
		rec.putNumber(vo.getPageCnt(), LEN_PAGE_CNT);
		rec.putNumber(vo.getViewCnt(), LEN_VIEW_CNT);
		rec.putText(vo.getTemplatePathNm(), LEN_TEMPLATE_PATH_NM);
		rec.putText(vo.getSecurityYn(), LEN_SECURITY_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public RpReportVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		RpReportVO vo = new RpReportVO();
		vo.setReportNo(rec.getText(LEN_REPORT_NO));
		vo.setReportNm(rec.getText(LEN_REPORT_NM));
		vo.setReportTypeCd(rec.getText(LEN_REPORT_TYPE_CD));
		vo.setOwnerDeptCd(rec.getText(LEN_OWNER_DEPT_CD));
		vo.setCycleCd(rec.getText(LEN_CYCLE_CD));
		vo.setPublishDt(rec.getText(LEN_PUBLISH_DT));
		vo.setPageCnt(rec.getNumber(LEN_PAGE_CNT));
		vo.setViewCnt(rec.getNumber(LEN_VIEW_CNT));
		vo.setTemplatePathNm(rec.getText(LEN_TEMPLATE_PATH_NM));
		vo.setSecurityYn(rec.getText(LEN_SECURITY_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<RpReportVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (RpReportVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<RpReportVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<RpReportVO> list = new ArrayList<RpReportVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				RpReportVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(RpReportVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<RpReportVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
