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
 * @Class Name : WsWorkPlanIfRecord.java
 * @Description : 근무계획 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     이정민         최초생성
 * @ 2020.09.02     윤태식         CSR-2020-0640 불필요 로그 정리
 * @ 2021.05.06     최동욱         CSR-2021-0545 금감원 지적사항 반영
 * @ 2023.03.01     장혜린         CSR-2023-0658 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class WsWorkPlanIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSW018";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 336;

	private static final int LEN_GUBUN = 1;
	/** 근무계획번호 */
	private static final int LEN_WORK_PLAN_NO = 14;
	/** 근무일자 */
	private static final int LEN_WORK_DT = 8;
	/** 상담원ID */
	private static final int LEN_AGENT_ID = 20;
	/** 상담원명 */
	private static final int LEN_AGENT_NM = 50;
	/** 상담팀 */
	private static final int LEN_TEAM_CD = 6;
	/** 근무조 */
	private static final int LEN_SHIFT_CD = 2;
	/** 시작시각 */
	private static final int LEN_START_TM = 4;
	/** 종료시각 */
	private static final int LEN_END_TM = 4;
	/** 휴게시간분 */
	private static final int LEN_BREAK_MI = 4;
	/** 연장근무여부 */
	private static final int LEN_OVERTIME_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(WsWorkPlanVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getWorkPlanNo(), LEN_WORK_PLAN_NO);
		rec.putText(vo.getWorkDt(), LEN_WORK_DT);
		rec.putText(vo.getAgentId(), LEN_AGENT_ID);
		rec.putText(vo.getAgentNm(), LEN_AGENT_NM);
		rec.putText(vo.getTeamCd(), LEN_TEAM_CD);
		rec.putText(vo.getShiftCd(), LEN_SHIFT_CD);
		rec.putText(vo.getStartTm(), LEN_START_TM);
		rec.putText(vo.getEndTm(), LEN_END_TM);
		rec.putNumber(vo.getBreakMi(), LEN_BREAK_MI);
		rec.putText(vo.getOvertimeYn(), LEN_OVERTIME_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public WsWorkPlanVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		WsWorkPlanVO vo = new WsWorkPlanVO();
		vo.setWorkPlanNo(rec.getText(LEN_WORK_PLAN_NO));
		vo.setWorkDt(rec.getText(LEN_WORK_DT));
		vo.setAgentId(rec.getText(LEN_AGENT_ID));
		vo.setAgentNm(rec.getText(LEN_AGENT_NM));
		vo.setTeamCd(rec.getText(LEN_TEAM_CD));
		vo.setShiftCd(rec.getText(LEN_SHIFT_CD));
		vo.setStartTm(rec.getText(LEN_START_TM));
		vo.setEndTm(rec.getText(LEN_END_TM));
		vo.setBreakMi(rec.getNumber(LEN_BREAK_MI));
		vo.setOvertimeYn(rec.getText(LEN_OVERTIME_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<WsWorkPlanVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (WsWorkPlanVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<WsWorkPlanVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<WsWorkPlanVO> list = new ArrayList<WsWorkPlanVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				WsWorkPlanVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(WsWorkPlanVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<WsWorkPlanVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
