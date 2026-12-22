package kr.co.nurilife.fis.gl.service;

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
 * @Class Name : GlClosingIfRecord.java
 * @Description : 결산작업 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     서준호         최초생성
 * @ 2013.05.27     오지은         CSR-2013-0575 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class GlClosingIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FISG004";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 390;

	private static final int LEN_GUBUN = 1;
	/** 결산번호 */
	private static final int LEN_CLOSING_NO = 14;
	/** 결산년월 */
	private static final int LEN_CLOSING_YM = 6;
	/** 결산구분 */
	private static final int LEN_CLOSING_TYPE_CD = 2;
	/** 결산작업명 */
	private static final int LEN_CLOSING_NM = 100;
	/** 작업순서 */
	private static final int LEN_WORK_ORDR = 3;
	/** 예정일자 */
	private static final int LEN_PLAN_DT = 8;
	/** 완료일자 */
	private static final int LEN_FINISH_DT = 8;
	/** 대상건수 */
	private static final int LEN_TARGET_CNT = 9;
	/** 당기손익금액 */
	private static final int LEN_PROFIT_AMT = 16;
	/** 강제마감여부 */
	private static final int LEN_FORCE_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(GlClosingVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getClosingNo(), LEN_CLOSING_NO);
		rec.putText(vo.getClosingYm(), LEN_CLOSING_YM);
		rec.putText(vo.getClosingTypeCd(), LEN_CLOSING_TYPE_CD);
		rec.putText(vo.getClosingNm(), LEN_CLOSING_NM);
		rec.putNumber(vo.getWorkOrdr(), LEN_WORK_ORDR);
		rec.putText(vo.getPlanDt(), LEN_PLAN_DT);
		rec.putText(vo.getFinishDt(), LEN_FINISH_DT);
		rec.putNumber(vo.getTargetCnt(), LEN_TARGET_CNT);
		rec.putNumber(vo.getProfitAmt(), LEN_PROFIT_AMT);
		rec.putText(vo.getForceYn(), LEN_FORCE_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public GlClosingVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		GlClosingVO vo = new GlClosingVO();
		vo.setClosingNo(rec.getText(LEN_CLOSING_NO));
		vo.setClosingYm(rec.getText(LEN_CLOSING_YM));
		vo.setClosingTypeCd(rec.getText(LEN_CLOSING_TYPE_CD));
		vo.setClosingNm(rec.getText(LEN_CLOSING_NM));
		vo.setWorkOrdr(rec.getNumber(LEN_WORK_ORDR));
		vo.setPlanDt(rec.getText(LEN_PLAN_DT));
		vo.setFinishDt(rec.getText(LEN_FINISH_DT));
		vo.setTargetCnt(rec.getNumber(LEN_TARGET_CNT));
		vo.setProfitAmt(rec.getNumber(LEN_PROFIT_AMT));
		vo.setForceYn(rec.getText(LEN_FORCE_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<GlClosingVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (GlClosingVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<GlClosingVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<GlClosingVO> list = new ArrayList<GlClosingVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				GlClosingVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(GlClosingVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getProfitAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<GlClosingVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
