package kr.co.nurilife.sfa.ac.service;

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
 * @Class Name : AcScheduleIfRecord.java
 * @Description : 영업일정 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.01     장혜린         최초생성
 * @ 2018.08.05     김성훈         CSR-2018-0500 차세대 전환 대응
 * @ 2023.04.14     김성훈         CSR-2023-0816 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class AcScheduleIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAA006";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 370;

	private static final int LEN_GUBUN = 1;
	/** 일정번호 */
	private static final int LEN_SCHEDULE_NO = 14;
	/** 설계사코드 */
	private static final int LEN_AGENT_CD = 8;
	/** 일정명 */
	private static final int LEN_SCHEDULE_NM = 100;
	/** 시작일자 */
	private static final int LEN_START_DT = 8;
	/** 종료일자 */
	private static final int LEN_END_DT = 8;
	/** 일정유형 */
	private static final int LEN_SCHEDULE_TYPE_CD = 2;
	/** 반복구분 */
	private static final int LEN_REPEAT_CD = 2;
	/** 알림분 */
	private static final int LEN_ALARM_MI = 4;
	/** 공유여부 */
	private static final int LEN_SHARE_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(AcScheduleVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getScheduleNo(), LEN_SCHEDULE_NO);
		rec.putText(vo.getAgentCd(), LEN_AGENT_CD);
		rec.putText(vo.getScheduleNm(), LEN_SCHEDULE_NM);
		rec.putText(vo.getStartDt(), LEN_START_DT);
		rec.putText(vo.getEndDt(), LEN_END_DT);
		rec.putText(vo.getScheduleTypeCd(), LEN_SCHEDULE_TYPE_CD);
		rec.putText(vo.getRepeatCd(), LEN_REPEAT_CD);
		rec.putNumber(vo.getAlarmMi(), LEN_ALARM_MI);
		rec.putText(vo.getShareYn(), LEN_SHARE_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public AcScheduleVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		AcScheduleVO vo = new AcScheduleVO();
		vo.setScheduleNo(rec.getText(LEN_SCHEDULE_NO));
		vo.setAgentCd(rec.getText(LEN_AGENT_CD));
		vo.setScheduleNm(rec.getText(LEN_SCHEDULE_NM));
		vo.setStartDt(rec.getText(LEN_START_DT));
		vo.setEndDt(rec.getText(LEN_END_DT));
		vo.setScheduleTypeCd(rec.getText(LEN_SCHEDULE_TYPE_CD));
		vo.setRepeatCd(rec.getText(LEN_REPEAT_CD));
		vo.setAlarmMi(rec.getNumber(LEN_ALARM_MI));
		vo.setShareYn(rec.getText(LEN_SHARE_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<AcScheduleVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (AcScheduleVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<AcScheduleVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<AcScheduleVO> list = new ArrayList<AcScheduleVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				AcScheduleVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(AcScheduleVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<AcScheduleVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
