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
 * @Class Name : RpRegulatoryIfRecord.java
 * @Description : 감독보고 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.28     황보람         최초생성
 * @ 2022.05.15     김성훈         CSR-2022-0296 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RpRegulatoryIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "DWSR012";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 487;

	private static final int LEN_GUBUN = 1;
	/** 제출번호 */
	private static final int LEN_REG_REPORT_NO = 14;
	/** 보고서명 */
	private static final int LEN_REG_REPORT_NM = 200;
	/** 감독기관 */
	private static final int LEN_AGENCY_CD = 2;
	/** 기준년월 */
	private static final int LEN_BASE_YM = 6;
	/** 제출기한일자 */
	private static final int LEN_DUE_DT = 8;
	/** 제출일자 */
	private static final int LEN_SUBMIT_DT = 8;
	/** 항목수 */
	private static final int LEN_ITEM_CNT = 7;
	/** 합계금액 */
	private static final int LEN_TOT_AMT = 15;
	/** 재제출횟수 */
	private static final int LEN_RESUBMIT_CNT = 3;
	/** 지연여부 */
	private static final int LEN_LATE_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(RpRegulatoryVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getRegReportNo(), LEN_REG_REPORT_NO);
		rec.putText(vo.getRegReportNm(), LEN_REG_REPORT_NM);
		rec.putText(vo.getAgencyCd(), LEN_AGENCY_CD);
		rec.putText(vo.getBaseYm(), LEN_BASE_YM);
		rec.putText(vo.getDueDt(), LEN_DUE_DT);
		rec.putText(vo.getSubmitDt(), LEN_SUBMIT_DT);
		rec.putNumber(vo.getItemCnt(), LEN_ITEM_CNT);
		rec.putNumber(vo.getTotAmt(), LEN_TOT_AMT);
		rec.putNumber(vo.getResubmitCnt(), LEN_RESUBMIT_CNT);
		rec.putText(vo.getLateYn(), LEN_LATE_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public RpRegulatoryVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		RpRegulatoryVO vo = new RpRegulatoryVO();
		vo.setRegReportNo(rec.getText(LEN_REG_REPORT_NO));
		vo.setRegReportNm(rec.getText(LEN_REG_REPORT_NM));
		vo.setAgencyCd(rec.getText(LEN_AGENCY_CD));
		vo.setBaseYm(rec.getText(LEN_BASE_YM));
		vo.setDueDt(rec.getText(LEN_DUE_DT));
		vo.setSubmitDt(rec.getText(LEN_SUBMIT_DT));
		vo.setItemCnt(rec.getNumber(LEN_ITEM_CNT));
		vo.setTotAmt(rec.getNumber(LEN_TOT_AMT));
		vo.setResubmitCnt(rec.getNumber(LEN_RESUBMIT_CNT));
		vo.setLateYn(rec.getText(LEN_LATE_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<RpRegulatoryVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (RpRegulatoryVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<RpRegulatoryVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<RpRegulatoryVO> list = new ArrayList<RpRegulatoryVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				RpRegulatoryVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(RpRegulatoryVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getTotAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<RpRegulatoryVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
