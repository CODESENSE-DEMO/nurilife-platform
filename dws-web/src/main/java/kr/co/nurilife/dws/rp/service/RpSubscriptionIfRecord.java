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
 * @Class Name : RpSubscriptionIfRecord.java
 * @Description : 보고서구독 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.14     최동욱         최초생성
 * @ 2018.11.01     김성훈         CSR-2018-0337 성능 개선(인덱스 힌트 추가)
 * @ 2021.05.12     최동욱         CSR-2021-0548 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RpSubscriptionIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "DWSR013";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 352;

	private static final int LEN_GUBUN = 1;
	/** 구독번호 */
	private static final int LEN_SUBSC_NO = 14;
	/** 보고서번호 */
	private static final int LEN_REPORT_NO = 14;
	/** 구독자ID */
	private static final int LEN_USER_ID = 20;
	/** 구독자명 */
	private static final int LEN_USER_NM = 50;
	/** 수신채널 */
	private static final int LEN_CHANNEL_CD = 2;
	/** 시작일자 */
	private static final int LEN_START_DT = 8;
	/** 종료일자 */
	private static final int LEN_END_DT = 8;
	/** 발송시각 */
	private static final int LEN_SEND_TM = 4;
	/** 파일형식 */
	private static final int LEN_FORMAT_CD = 2;
	/** 발송횟수 */
	private static final int LEN_SEND_CNT = 7;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(RpSubscriptionVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getSubscNo(), LEN_SUBSC_NO);
		rec.putText(vo.getReportNo(), LEN_REPORT_NO);
		rec.putText(vo.getUserId(), LEN_USER_ID);
		rec.putText(vo.getUserNm(), LEN_USER_NM);
		rec.putText(vo.getChannelCd(), LEN_CHANNEL_CD);
		rec.putText(vo.getStartDt(), LEN_START_DT);
		rec.putText(vo.getEndDt(), LEN_END_DT);
		rec.putText(vo.getSendTm(), LEN_SEND_TM);
		rec.putText(vo.getFormatCd(), LEN_FORMAT_CD);
		rec.putNumber(vo.getSendCnt(), LEN_SEND_CNT);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public RpSubscriptionVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		RpSubscriptionVO vo = new RpSubscriptionVO();
		vo.setSubscNo(rec.getText(LEN_SUBSC_NO));
		vo.setReportNo(rec.getText(LEN_REPORT_NO));
		vo.setUserId(rec.getText(LEN_USER_ID));
		vo.setUserNm(rec.getText(LEN_USER_NM));
		vo.setChannelCd(rec.getText(LEN_CHANNEL_CD));
		vo.setStartDt(rec.getText(LEN_START_DT));
		vo.setEndDt(rec.getText(LEN_END_DT));
		vo.setSendTm(rec.getText(LEN_SEND_TM));
		vo.setFormatCd(rec.getText(LEN_FORMAT_CD));
		vo.setSendCnt(rec.getNumber(LEN_SEND_CNT));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<RpSubscriptionVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (RpSubscriptionVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<RpSubscriptionVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<RpSubscriptionVO> list = new ArrayList<RpSubscriptionVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				RpSubscriptionVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(RpSubscriptionVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<RpSubscriptionVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
