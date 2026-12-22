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
 * @Class Name : WsSkillGroupIfRecord.java
 * @Description : 스킬그룹 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     서준호         최초생성
 * @ 2020.03.26     윤태식         CSR-2020-0785 컬럼 추가에 따른 수정
 * @ 2022.12.28     황보람         CSR-2022-0412 조회조건 추가
 * @ 2024.02.04     오지은         CSR-2024-0216 페이징 오류 수정
 * @ 2024.04.26     이정민         CSR-2024-0269 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class WsSkillGroupIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSW019";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 383;

	private static final int LEN_GUBUN = 1;
	/** 스킬번호 */
	private static final int LEN_SKILL_NO = 14;
	/** 스킬명 */
	private static final int LEN_SKILL_NM = 100;
	/** 스킬유형 */
	private static final int LEN_SKILL_TYPE_CD = 2;
	/** 우선순위 */
	private static final int LEN_PRIORITY_NO = 3;
	/** 상담원수 */
	private static final int LEN_AGENT_CNT = 5;
	/** 목표응답초 */
	private static final int LEN_SLA_SEC = 4;
	/** 목표응대율 */
	private static final int LEN_TARGET_RATE = 10;
	/** 초과전환스킬 */
	private static final int LEN_OVERFLOW_SKILL_NO = 14;
	/** 적용일자 */
	private static final int LEN_APPLY_DT = 8;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(WsSkillGroupVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getSkillNo(), LEN_SKILL_NO);
		rec.putText(vo.getSkillNm(), LEN_SKILL_NM);
		rec.putText(vo.getSkillTypeCd(), LEN_SKILL_TYPE_CD);
		rec.putNumber(vo.getPriorityNo(), LEN_PRIORITY_NO);
		rec.putNumber(vo.getAgentCnt(), LEN_AGENT_CNT);
		rec.putNumber(vo.getSlaSec(), LEN_SLA_SEC);
		rec.putNumber(vo.getTargetRate(), LEN_TARGET_RATE);
		rec.putText(vo.getOverflowSkillNo(), LEN_OVERFLOW_SKILL_NO);
		rec.putText(vo.getApplyDt(), LEN_APPLY_DT);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public WsSkillGroupVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		WsSkillGroupVO vo = new WsSkillGroupVO();
		vo.setSkillNo(rec.getText(LEN_SKILL_NO));
		vo.setSkillNm(rec.getText(LEN_SKILL_NM));
		vo.setSkillTypeCd(rec.getText(LEN_SKILL_TYPE_CD));
		vo.setPriorityNo(rec.getNumber(LEN_PRIORITY_NO));
		vo.setAgentCnt(rec.getNumber(LEN_AGENT_CNT));
		vo.setSlaSec(rec.getNumber(LEN_SLA_SEC));
		vo.setTargetRate(rec.getNumber(LEN_TARGET_RATE));
		vo.setOverflowSkillNo(rec.getText(LEN_OVERFLOW_SKILL_NO));
		vo.setApplyDt(rec.getText(LEN_APPLY_DT));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<WsSkillGroupVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (WsSkillGroupVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<WsSkillGroupVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<WsSkillGroupVO> list = new ArrayList<WsSkillGroupVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				WsSkillGroupVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(WsSkillGroupVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<WsSkillGroupVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
