package kr.co.nurilife.sfa.cm.service;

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
 * @Class Name : CmPromotionIfRecord.java
 * @Description : 시책 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     윤태식         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CmPromotionIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAC009";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 398;

	private static final int LEN_GUBUN = 1;
	/** 시책번호 */
	private static final int LEN_PROMO_NO = 14;
	/** 시책명 */
	private static final int LEN_PROMO_NM = 100;
	/** 적용시작일자 */
	private static final int LEN_APPLY_START_DT = 8;
	/** 적용종료일자 */
	private static final int LEN_APPLY_END_DT = 8;
	/** 대상상품분류 */
	private static final int LEN_PROD_CAT_CD = 2;
	/** 최소계약건수 */
	private static final int LEN_MIN_CONT_CNT = 5;
	/** 최소보험료금액 */
	private static final int LEN_MIN_PREM_AMT = 12;
	/** 시상금액 */
	private static final int LEN_REWARD_AMT = 12;
	/** 시상한도금액 */
	private static final int LEN_REWARD_LIMIT_AMT = 13;
	/** 중복시상여부 */
	private static final int LEN_DUP_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(CmPromotionVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getPromoNo(), LEN_PROMO_NO);
		rec.putText(vo.getPromoNm(), LEN_PROMO_NM);
		rec.putText(vo.getApplyStartDt(), LEN_APPLY_START_DT);
		rec.putText(vo.getApplyEndDt(), LEN_APPLY_END_DT);
		rec.putText(vo.getProdCatCd(), LEN_PROD_CAT_CD);
		rec.putNumber(vo.getMinContCnt(), LEN_MIN_CONT_CNT);
		rec.putNumber(vo.getMinPremAmt(), LEN_MIN_PREM_AMT);
		rec.putNumber(vo.getRewardAmt(), LEN_REWARD_AMT);
		rec.putNumber(vo.getRewardLimitAmt(), LEN_REWARD_LIMIT_AMT);
		rec.putText(vo.getDupYn(), LEN_DUP_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public CmPromotionVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		CmPromotionVO vo = new CmPromotionVO();
		vo.setPromoNo(rec.getText(LEN_PROMO_NO));
		vo.setPromoNm(rec.getText(LEN_PROMO_NM));
		vo.setApplyStartDt(rec.getText(LEN_APPLY_START_DT));
		vo.setApplyEndDt(rec.getText(LEN_APPLY_END_DT));
		vo.setProdCatCd(rec.getText(LEN_PROD_CAT_CD));
		vo.setMinContCnt(rec.getNumber(LEN_MIN_CONT_CNT));
		vo.setMinPremAmt(rec.getNumber(LEN_MIN_PREM_AMT));
		vo.setRewardAmt(rec.getNumber(LEN_REWARD_AMT));
		vo.setRewardLimitAmt(rec.getNumber(LEN_REWARD_LIMIT_AMT));
		vo.setDupYn(rec.getText(LEN_DUP_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<CmPromotionVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (CmPromotionVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<CmPromotionVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<CmPromotionVO> list = new ArrayList<CmPromotionVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				CmPromotionVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(CmPromotionVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getMinPremAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<CmPromotionVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
