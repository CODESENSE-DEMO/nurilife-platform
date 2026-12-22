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
 * @Class Name : CmEventIfRecord.java
 * @Description : 고객이벤트 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.10     황보람         최초생성
 * @ 2020.09.27     조은비         CSR-2020-0761 컬럼 추가에 따른 수정
 * @ 2021.06.16     장혜린         CSR-2021-0759 예외처리 보완
 * @ 2023.07.19     최동욱         CSR-2023-0265 상품 개정 반영
 * @ 2023.12.13     정수진         CSR-2023-0801 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CmEventIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAC010";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 488;

	private static final int LEN_GUBUN = 1;
	/** 이벤트번호 */
	private static final int LEN_EVENT_NO = 14;
	/** 이벤트명 */
	private static final int LEN_EVENT_NM = 100;
	/** 시작일자 */
	private static final int LEN_START_DT = 8;
	/** 종료일자 */
	private static final int LEN_END_DT = 8;
	/** 당첨자수 */
	private static final int LEN_WINNER_CNT = 7;
	/** 경품명 */
	private static final int LEN_GIFT_NM = 100;
	/** 경품금액 */
	private static final int LEN_GIFT_AMT = 10;
	/** 응모자수 */
	private static final int LEN_APPLY_CNT = 9;
	/** 발표일자 */
	private static final int LEN_ANNOUNCE_DT = 8;
	/** 제세공과금대상여부 */
	private static final int LEN_TAX_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(CmEventVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getEventNo(), LEN_EVENT_NO);
		rec.putText(vo.getEventNm(), LEN_EVENT_NM);
		rec.putText(vo.getStartDt(), LEN_START_DT);
		rec.putText(vo.getEndDt(), LEN_END_DT);
		rec.putNumber(vo.getWinnerCnt(), LEN_WINNER_CNT);
		rec.putText(vo.getGiftNm(), LEN_GIFT_NM);
		rec.putNumber(vo.getGiftAmt(), LEN_GIFT_AMT);
		rec.putNumber(vo.getApplyCnt(), LEN_APPLY_CNT);
		rec.putText(vo.getAnnounceDt(), LEN_ANNOUNCE_DT);
		rec.putText(vo.getTaxYn(), LEN_TAX_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public CmEventVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		CmEventVO vo = new CmEventVO();
		vo.setEventNo(rec.getText(LEN_EVENT_NO));
		vo.setEventNm(rec.getText(LEN_EVENT_NM));
		vo.setStartDt(rec.getText(LEN_START_DT));
		vo.setEndDt(rec.getText(LEN_END_DT));
		vo.setWinnerCnt(rec.getNumber(LEN_WINNER_CNT));
		vo.setGiftNm(rec.getText(LEN_GIFT_NM));
		vo.setGiftAmt(rec.getNumber(LEN_GIFT_AMT));
		vo.setApplyCnt(rec.getNumber(LEN_APPLY_CNT));
		vo.setAnnounceDt(rec.getText(LEN_ANNOUNCE_DT));
		vo.setTaxYn(rec.getText(LEN_TAX_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<CmEventVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (CmEventVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<CmEventVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<CmEventVO> list = new ArrayList<CmEventVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				CmEventVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(CmEventVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getGiftAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<CmEventVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
