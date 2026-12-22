package kr.co.nurilife.ccs.qa.service;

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
 * @Class Name : QaEvaluationIfRecord.java
 * @Description : 상담품질평가 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.08     정수진         최초생성
 * @ 2020.09.24     김성훈         CSR-2020-0509 운영 오류 수정
 * @ 2023.06.03     임재현         CSR-2023-0421 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class QaEvaluationIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSQ016";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 375;

	private static final int LEN_GUBUN = 1;
	/** 평가번호 */
	private static final int LEN_EVAL_NO = 14;
	/** 평가년월 */
	private static final int LEN_EVAL_YM = 6;
	/** 상담원ID */
	private static final int LEN_AGENT_ID = 20;
	/** 상담원명 */
	private static final int LEN_AGENT_NM = 50;
	/** 콜번호 */
	private static final int LEN_CALL_NO = 20;
	/** 평가일자 */
	private static final int LEN_EVAL_DT = 8;
	/** 총점 */
	private static final int LEN_SCORE_TOT = 4;
	/** 스크립트점수 */
	private static final int LEN_SCORE_SCRIPT = 3;
	/** 친절도점수 */
	private static final int LEN_SCORE_KIND = 3;
	/** 업무지식점수 */
	private static final int LEN_SCORE_SKILL = 3;
	/** 평가자ID */
	private static final int LEN_EVALUATOR_ID = 20;
	/** 이의신청여부 */
	private static final int LEN_OBJECTION_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(QaEvaluationVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getEvalNo(), LEN_EVAL_NO);
		rec.putText(vo.getEvalYm(), LEN_EVAL_YM);
		rec.putText(vo.getAgentId(), LEN_AGENT_ID);
		rec.putText(vo.getAgentNm(), LEN_AGENT_NM);
		rec.putText(vo.getCallNo(), LEN_CALL_NO);
		rec.putText(vo.getEvalDt(), LEN_EVAL_DT);
		rec.putNumber(vo.getScoreTot(), LEN_SCORE_TOT);
		rec.putNumber(vo.getScoreScript(), LEN_SCORE_SCRIPT);
		rec.putNumber(vo.getScoreKind(), LEN_SCORE_KIND);
		rec.putNumber(vo.getScoreSkill(), LEN_SCORE_SKILL);
		rec.putText(vo.getEvaluatorId(), LEN_EVALUATOR_ID);
		rec.putText(vo.getObjectionYn(), LEN_OBJECTION_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public QaEvaluationVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		QaEvaluationVO vo = new QaEvaluationVO();
		vo.setEvalNo(rec.getText(LEN_EVAL_NO));
		vo.setEvalYm(rec.getText(LEN_EVAL_YM));
		vo.setAgentId(rec.getText(LEN_AGENT_ID));
		vo.setAgentNm(rec.getText(LEN_AGENT_NM));
		vo.setCallNo(rec.getText(LEN_CALL_NO));
		vo.setEvalDt(rec.getText(LEN_EVAL_DT));
		vo.setScoreTot(rec.getNumber(LEN_SCORE_TOT));
		vo.setScoreScript(rec.getNumber(LEN_SCORE_SCRIPT));
		vo.setScoreKind(rec.getNumber(LEN_SCORE_KIND));
		vo.setScoreSkill(rec.getNumber(LEN_SCORE_SKILL));
		vo.setEvaluatorId(rec.getText(LEN_EVALUATOR_ID));
		vo.setObjectionYn(rec.getText(LEN_OBJECTION_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<QaEvaluationVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (QaEvaluationVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<QaEvaluationVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<QaEvaluationVO> list = new ArrayList<QaEvaluationVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				QaEvaluationVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(QaEvaluationVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<QaEvaluationVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
