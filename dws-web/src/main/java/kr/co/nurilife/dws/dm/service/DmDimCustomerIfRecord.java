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
 * @Class Name : DmDimCustomerIfRecord.java
 * @Description : 고객차원 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.08     서준호         최초생성
 * @ 2019.05.20     황보람         CSR-2019-0597 조회조건 추가
 * @ 2019.12.20     황보람         CSR-2019-0439 컬럼 추가에 따른 수정
 * @ 2020.01.19     윤태식         CSR-2020-0305 권한 체크 추가
 * @ 2021.08.04     권혁진         CSR-2021-0421 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class DmDimCustomerIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "DWSD004";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 333;

	private static final int LEN_GUBUN = 1;
	/** 고객키 */
	private static final int LEN_CUST_KEY = 14;
	/** 고객번호 */
	private static final int LEN_CUST_NO = 10;
	/** 고객명 */
	private static final int LEN_CUST_NM = 50;
	/** 연령대 */
	private static final int LEN_AGE_GRP_CD = 2;
	/** 성별 */
	private static final int LEN_SEX_CD = 1;
	/** 지역 */
	private static final int LEN_REGION_CD = 2;
	/** 고객등급 */
	private static final int LEN_CUST_GRADE_CD = 2;
	/** 연소득금액 */
	private static final int LEN_INCOME_AMT = 12;
	/** 유효시작일자 */
	private static final int LEN_VALID_START_DT = 8;
	/** 유효종료일자 */
	private static final int LEN_VALID_END_DT = 8;
	/** 현재여부 */
	private static final int LEN_CURRENT_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(DmDimCustomerVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getCustKey(), LEN_CUST_KEY);
		rec.putText(vo.getCustNo(), LEN_CUST_NO);
		rec.putText(vo.getCustNm(), LEN_CUST_NM);
		rec.putText(vo.getAgeGrpCd(), LEN_AGE_GRP_CD);
		rec.putText(vo.getSexCd(), LEN_SEX_CD);
		rec.putText(vo.getRegionCd(), LEN_REGION_CD);
		rec.putText(vo.getCustGradeCd(), LEN_CUST_GRADE_CD);
		rec.putNumber(vo.getIncomeAmt(), LEN_INCOME_AMT);
		rec.putText(vo.getValidStartDt(), LEN_VALID_START_DT);
		rec.putText(vo.getValidEndDt(), LEN_VALID_END_DT);
		rec.putText(vo.getCurrentYn(), LEN_CURRENT_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public DmDimCustomerVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		DmDimCustomerVO vo = new DmDimCustomerVO();
		vo.setCustKey(rec.getText(LEN_CUST_KEY));
		vo.setCustNo(rec.getText(LEN_CUST_NO));
		vo.setCustNm(rec.getText(LEN_CUST_NM));
		vo.setAgeGrpCd(rec.getText(LEN_AGE_GRP_CD));
		vo.setSexCd(rec.getText(LEN_SEX_CD));
		vo.setRegionCd(rec.getText(LEN_REGION_CD));
		vo.setCustGradeCd(rec.getText(LEN_CUST_GRADE_CD));
		vo.setIncomeAmt(rec.getNumber(LEN_INCOME_AMT));
		vo.setValidStartDt(rec.getText(LEN_VALID_START_DT));
		vo.setValidEndDt(rec.getText(LEN_VALID_END_DT));
		vo.setCurrentYn(rec.getText(LEN_CURRENT_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<DmDimCustomerVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (DmDimCustomerVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<DmDimCustomerVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<DmDimCustomerVO> list = new ArrayList<DmDimCustomerVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				DmDimCustomerVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(DmDimCustomerVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getIncomeAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<DmDimCustomerVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
