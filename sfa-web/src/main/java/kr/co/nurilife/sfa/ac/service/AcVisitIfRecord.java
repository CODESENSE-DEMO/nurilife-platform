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
 * @Class Name : AcVisitIfRecord.java
 * @Description : 방문활동 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     황보람         최초생성
 * @ 2022.07.05     김성훈         CSR-2022-0177 성능 개선(인덱스 힌트 추가)
 * @ 2023.11.09     조은비         CSR-2023-0729 상품 개정 반영
 * @ 2024.07.18     김성훈         CSR-2024-0742 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class AcVisitIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAA004";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 433;

	private static final int LEN_GUBUN = 1;
	/** 방문번호 */
	private static final int LEN_VISIT_NO = 14;
	/** 설계사코드 */
	private static final int LEN_AGENT_CD = 8;
	/** 고객번호 */
	private static final int LEN_CUST_NO = 10;
	/** 고객명 */
	private static final int LEN_CUST_NM = 50;
	/** 방문일자 */
	private static final int LEN_VISIT_DT = 8;
	/** 방문시각 */
	private static final int LEN_VISIT_TM = 4;
	/** 방문목적 */
	private static final int LEN_VISIT_PURPOSE_CD = 2;
	/** 방문장소명 */
	private static final int LEN_PLACE_NM = 100;
	/** 소요시간분 */
	private static final int LEN_DURATION_MI = 4;
	/** 차회방문일자 */
	private static final int LEN_NEXT_VISIT_DT = 8;
	/** 활동결과 */
	private static final int LEN_RESULT_CD = 2;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(AcVisitVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getVisitNo(), LEN_VISIT_NO);
		rec.putText(vo.getAgentCd(), LEN_AGENT_CD);
		rec.putText(vo.getCustNo(), LEN_CUST_NO);
		rec.putText(vo.getCustNm(), LEN_CUST_NM);
		rec.putText(vo.getVisitDt(), LEN_VISIT_DT);
		rec.putText(vo.getVisitTm(), LEN_VISIT_TM);
		rec.putText(vo.getVisitPurposeCd(), LEN_VISIT_PURPOSE_CD);
		rec.putText(vo.getPlaceNm(), LEN_PLACE_NM);
		rec.putNumber(vo.getDurationMi(), LEN_DURATION_MI);
		rec.putText(vo.getNextVisitDt(), LEN_NEXT_VISIT_DT);
		rec.putText(vo.getResultCd(), LEN_RESULT_CD);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public AcVisitVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		AcVisitVO vo = new AcVisitVO();
		vo.setVisitNo(rec.getText(LEN_VISIT_NO));
		vo.setAgentCd(rec.getText(LEN_AGENT_CD));
		vo.setCustNo(rec.getText(LEN_CUST_NO));
		vo.setCustNm(rec.getText(LEN_CUST_NM));
		vo.setVisitDt(rec.getText(LEN_VISIT_DT));
		vo.setVisitTm(rec.getText(LEN_VISIT_TM));
		vo.setVisitPurposeCd(rec.getText(LEN_VISIT_PURPOSE_CD));
		vo.setPlaceNm(rec.getText(LEN_PLACE_NM));
		vo.setDurationMi(rec.getNumber(LEN_DURATION_MI));
		vo.setNextVisitDt(rec.getText(LEN_NEXT_VISIT_DT));
		vo.setResultCd(rec.getText(LEN_RESULT_CD));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<AcVisitVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (AcVisitVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<AcVisitVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<AcVisitVO> list = new ArrayList<AcVisitVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				AcVisitVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(AcVisitVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<AcVisitVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
