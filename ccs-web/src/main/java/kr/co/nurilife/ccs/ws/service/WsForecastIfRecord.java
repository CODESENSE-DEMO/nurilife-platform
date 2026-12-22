package kr.co.nurilife.ccs.ws.service;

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
 * @Class Name : WsForecastIfRecord.java
 * @Description : 콜예측 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     최동욱         최초생성
 * @ 2020.09.28     황보람         CSR-2020-0492 정렬순서 변경
 * @ 2021.05.03     서준호         CSR-2021-0577 조회조건 추가
 * @ 2021.11.04     김성훈         CSR-2021-0624 금감원 지적사항 반영
 * @ 2022.06.22     권혁진         CSR-2022-0030 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class WsForecastIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSW020";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 382;

	private static final int LEN_GUBUN = 1;
	/** 예측번호 */
	private static final int LEN_FORECAST_NO = 14;
	/** 예측일자 */
	private static final int LEN_BASE_DT = 8;
	/** 시간대 */
	private static final int LEN_TIME_SLOT_CD = 2;
	/** 예측명 */
	private static final int LEN_FORECAST_NM = 100;
	/** 예상콜수 */
	private static final int LEN_EXPECT_CNT = 7;
	/** 실제콜수 */
	private static final int LEN_ACTUAL_CNT = 7;
	/** 평균처리초 */
	private static final int LEN_AHT_SEC = 5;
	/** 필요상담원수 */
	private static final int LEN_NEED_AGENT_CNT = 5;
	/** 오차율 */
	private static final int LEN_ERROR_RATE = 10;
	/** 휴일여부 */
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
	public byte[] format(WsForecastVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getForecastNo(), LEN_FORECAST_NO);
		rec.putText(vo.getBaseDt(), LEN_BASE_DT);
		rec.putText(vo.getTimeSlotCd(), LEN_TIME_SLOT_CD);
		rec.putText(vo.getForecastNm(), LEN_FORECAST_NM);
		rec.putNumber(vo.getExpectCnt(), LEN_EXPECT_CNT);
		rec.putNumber(vo.getActualCnt(), LEN_ACTUAL_CNT);
		rec.putNumber(vo.getAhtSec(), LEN_AHT_SEC);
		rec.putNumber(vo.getNeedAgentCnt(), LEN_NEED_AGENT_CNT);
		rec.putNumber(vo.getErrorRate(), LEN_ERROR_RATE);
		rec.putText(vo.getHolidayYn(), LEN_HOLIDAY_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public WsForecastVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		WsForecastVO vo = new WsForecastVO();
		vo.setForecastNo(rec.getText(LEN_FORECAST_NO));
		vo.setBaseDt(rec.getText(LEN_BASE_DT));
		vo.setTimeSlotCd(rec.getText(LEN_TIME_SLOT_CD));
		vo.setForecastNm(rec.getText(LEN_FORECAST_NM));
		vo.setExpectCnt(rec.getNumber(LEN_EXPECT_CNT));
		vo.setActualCnt(rec.getNumber(LEN_ACTUAL_CNT));
		vo.setAhtSec(rec.getNumber(LEN_AHT_SEC));
		vo.setNeedAgentCnt(rec.getNumber(LEN_NEED_AGENT_CNT));
		vo.setErrorRate(rec.getNumber(LEN_ERROR_RATE));
		vo.setHolidayYn(rec.getText(LEN_HOLIDAY_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<WsForecastVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (WsForecastVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<WsForecastVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<WsForecastVO> list = new ArrayList<WsForecastVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				WsForecastVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(WsForecastVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<WsForecastVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
