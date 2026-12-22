package kr.co.nurilife.sfa.pf.service;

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
 * @Class Name : PfTargetIfRecord.java
 * @Description : 영업목표 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     신미경         최초생성
 * @ 2023.06.18     이정민         CSR-2023-0183 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PfTargetIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAP013";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 403;

	private static final int LEN_GUBUN = 1;
	/** 목표번호 */
	private static final int LEN_TARGET_NO = 14;
	/** 목표년월 */
	private static final int LEN_TARGET_YM = 6;
	/** 조직코드 */
	private static final int LEN_ORG_CD = 6;
	/** 조직명 */
	private static final int LEN_ORG_NM = 100;
	/** 목표유형 */
	private static final int LEN_TARGET_TYPE_CD = 2;
	/** 목표건수 */
	private static final int LEN_TARGET_CNT = 7;
	/** 목표금액 */
	private static final int LEN_TARGET_AMT = 15;
	/** 실적건수 */
	private static final int LEN_RESULT_CNT = 7;
	/** 실적금액 */
	private static final int LEN_RESULT_AMT = 15;
	/** 기준일자 */
	private static final int LEN_BASE_DT = 8;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(PfTargetVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getTargetNo(), LEN_TARGET_NO);
		rec.putText(vo.getTargetYm(), LEN_TARGET_YM);
		rec.putText(vo.getOrgCd(), LEN_ORG_CD);
		rec.putText(vo.getOrgNm(), LEN_ORG_NM);
		rec.putText(vo.getTargetTypeCd(), LEN_TARGET_TYPE_CD);
		rec.putNumber(vo.getTargetCnt(), LEN_TARGET_CNT);
		rec.putNumber(vo.getTargetAmt(), LEN_TARGET_AMT);
		rec.putNumber(vo.getResultCnt(), LEN_RESULT_CNT);
		rec.putNumber(vo.getResultAmt(), LEN_RESULT_AMT);
		rec.putText(vo.getBaseDt(), LEN_BASE_DT);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public PfTargetVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		PfTargetVO vo = new PfTargetVO();
		vo.setTargetNo(rec.getText(LEN_TARGET_NO));
		vo.setTargetYm(rec.getText(LEN_TARGET_YM));
		vo.setOrgCd(rec.getText(LEN_ORG_CD));
		vo.setOrgNm(rec.getText(LEN_ORG_NM));
		vo.setTargetTypeCd(rec.getText(LEN_TARGET_TYPE_CD));
		vo.setTargetCnt(rec.getNumber(LEN_TARGET_CNT));
		vo.setTargetAmt(rec.getNumber(LEN_TARGET_AMT));
		vo.setResultCnt(rec.getNumber(LEN_RESULT_CNT));
		vo.setResultAmt(rec.getNumber(LEN_RESULT_AMT));
		vo.setBaseDt(rec.getText(LEN_BASE_DT));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<PfTargetVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (PfTargetVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<PfTargetVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<PfTargetVO> list = new ArrayList<PfTargetVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				PfTargetVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(PfTargetVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getTargetAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<PfTargetVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
