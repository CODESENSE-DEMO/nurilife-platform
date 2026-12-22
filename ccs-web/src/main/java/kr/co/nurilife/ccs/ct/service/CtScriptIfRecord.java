package kr.co.nurilife.ccs.ct.service;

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
 * @Class Name : CtScriptIfRecord.java
 * @Description : 상담스크립트 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     장혜린         최초생성
 * @ 2015.02.03     임재현         CSR-2015-0386 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CtScriptIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSC011";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 675;

	private static final int LEN_GUBUN = 1;
	/** 스크립트번호 */
	private static final int LEN_SCRIPT_NO = 14;
	/** 스크립트명 */
	private static final int LEN_SCRIPT_NM = 200;
	/** 분류 */
	private static final int LEN_CATEGORY_CD = 2;
	/** 스크립트내용 */
	private static final int LEN_SCRIPT_CN = 200;
	/** 적용시작일자 */
	private static final int LEN_APPLY_START_DT = 8;
	/** 적용종료일자 */
	private static final int LEN_APPLY_END_DT = 8;
	/** 사용횟수 */
	private static final int LEN_USE_CNT = 9;
	/** 버전 */
	private static final int LEN_VERSION_NO = 10;
	/** 필수안내여부 */
	private static final int LEN_MANDATORY_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(CtScriptVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getScriptNo(), LEN_SCRIPT_NO);
		rec.putText(vo.getScriptNm(), LEN_SCRIPT_NM);
		rec.putText(vo.getCategoryCd(), LEN_CATEGORY_CD);
		rec.putText(vo.getScriptCn(), LEN_SCRIPT_CN);
		rec.putText(vo.getApplyStartDt(), LEN_APPLY_START_DT);
		rec.putText(vo.getApplyEndDt(), LEN_APPLY_END_DT);
		rec.putNumber(vo.getUseCnt(), LEN_USE_CNT);
		rec.putText(vo.getVersionNo(), LEN_VERSION_NO);
		rec.putText(vo.getMandatoryYn(), LEN_MANDATORY_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public CtScriptVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		CtScriptVO vo = new CtScriptVO();
		vo.setScriptNo(rec.getText(LEN_SCRIPT_NO));
		vo.setScriptNm(rec.getText(LEN_SCRIPT_NM));
		vo.setCategoryCd(rec.getText(LEN_CATEGORY_CD));
		vo.setScriptCn(rec.getText(LEN_SCRIPT_CN));
		vo.setApplyStartDt(rec.getText(LEN_APPLY_START_DT));
		vo.setApplyEndDt(rec.getText(LEN_APPLY_END_DT));
		vo.setUseCnt(rec.getNumber(LEN_USE_CNT));
		vo.setVersionNo(rec.getText(LEN_VERSION_NO));
		vo.setMandatoryYn(rec.getText(LEN_MANDATORY_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<CtScriptVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (CtScriptVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<CtScriptVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<CtScriptVO> list = new ArrayList<CtScriptVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				CtScriptVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(CtScriptVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<CtScriptVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
