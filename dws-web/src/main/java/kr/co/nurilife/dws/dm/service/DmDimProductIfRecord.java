package kr.co.nurilife.dws.dm.service;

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
 * @Class Name : DmDimProductIfRecord.java
 * @Description : 상품차원 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     한승우         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class DmDimProductIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "DWSD005";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 380;

	private static final int LEN_GUBUN = 1;
	/** 상품키 */
	private static final int LEN_PROD_KEY = 14;
	/** 상품코드 */
	private static final int LEN_PROD_CD = 5;
	/** 상품명 */
	private static final int LEN_PROD_NM = 100;
	/** 상품분류 */
	private static final int LEN_PROD_CAT_CD = 2;
	/** 담보유형 */
	private static final int LEN_COVER_TYPE_CD = 2;
	/** 판매시작일자 */
	private static final int LEN_SALE_START_DT = 8;
	/** 판매종료일자 */
	private static final int LEN_SALE_END_DT = 8;
	/** 기준보험료금액 */
	private static final int LEN_BASE_PREM_AMT = 12;
	/** 버전 */
	private static final int LEN_VERSION_NO = 5;
	/** 판매여부 */
	private static final int LEN_SALE_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(DmDimProductVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getProdKey(), LEN_PROD_KEY);
		rec.putText(vo.getProdCd(), LEN_PROD_CD);
		rec.putText(vo.getProdNm(), LEN_PROD_NM);
		rec.putText(vo.getProdCatCd(), LEN_PROD_CAT_CD);
		rec.putText(vo.getCoverTypeCd(), LEN_COVER_TYPE_CD);
		rec.putText(vo.getSaleStartDt(), LEN_SALE_START_DT);
		rec.putText(vo.getSaleEndDt(), LEN_SALE_END_DT);
		rec.putNumber(vo.getBasePremAmt(), LEN_BASE_PREM_AMT);
		rec.putNumber(vo.getVersionNo(), LEN_VERSION_NO);
		rec.putText(vo.getSaleYn(), LEN_SALE_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public DmDimProductVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		DmDimProductVO vo = new DmDimProductVO();
		vo.setProdKey(rec.getText(LEN_PROD_KEY));
		vo.setProdCd(rec.getText(LEN_PROD_CD));
		vo.setProdNm(rec.getText(LEN_PROD_NM));
		vo.setProdCatCd(rec.getText(LEN_PROD_CAT_CD));
		vo.setCoverTypeCd(rec.getText(LEN_COVER_TYPE_CD));
		vo.setSaleStartDt(rec.getText(LEN_SALE_START_DT));
		vo.setSaleEndDt(rec.getText(LEN_SALE_END_DT));
		vo.setBasePremAmt(rec.getNumber(LEN_BASE_PREM_AMT));
		vo.setVersionNo(rec.getNumber(LEN_VERSION_NO));
		vo.setSaleYn(rec.getText(LEN_SALE_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<DmDimProductVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (DmDimProductVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<DmDimProductVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<DmDimProductVO> list = new ArrayList<DmDimProductVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				DmDimProductVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(DmDimProductVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getBasePremAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<DmDimProductVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
