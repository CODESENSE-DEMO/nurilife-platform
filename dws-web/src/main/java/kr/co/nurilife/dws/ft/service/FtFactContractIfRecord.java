package kr.co.nurilife.dws.ft.service;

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
 * @Class Name : FtFactContractIfRecord.java
 * @Description : 계약팩트 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.04     정수진         최초생성
 * @ 2018.01.05     이정민         CSR-2018-0066 상품 개정 반영
 * @ 2018.06.09     오지은         CSR-2018-0049 페이징 오류 수정
 * @ 2021.11.26     황보람         CSR-2021-0063 화면 항목 변경
 * @ 2022.05.15     신미경         CSR-2022-0038 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class FtFactContractIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "DWSF007";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 437;

	private static final int LEN_GUBUN = 1;
	/** 팩트번호 */
	private static final int LEN_FACT_CONT_NO = 20;
	/** 기준일자 */
	private static final int LEN_BASE_DT = 8;
	/** 계약번호 */
	private static final int LEN_CONT_NO = 14;
	/** 상품키 */
	private static final int LEN_PROD_KEY = 14;
	/** 조직키 */
	private static final int LEN_ORG_KEY = 14;
	/** 계약건수 */
	private static final int LEN_CONT_CNT = 9;
	/** 월초보험료금액 */
	private static final int LEN_PREM_AMT = 15;
	/** 가입금액 */
	private static final int LEN_SUM_ASSURED_AMT = 15;
	/** 유지개월 */
	private static final int LEN_PERSIST_MM = 4;
	/** 실효해약여부 */
	private static final int LEN_LAPSE_YN = 1;
	/** 계약명 */
	private static final int LEN_CONT_NM = 100;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(FtFactContractVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getFactContNo(), LEN_FACT_CONT_NO);
		rec.putText(vo.getBaseDt(), LEN_BASE_DT);
		rec.putText(vo.getContNo(), LEN_CONT_NO);
		rec.putText(vo.getProdKey(), LEN_PROD_KEY);
		rec.putText(vo.getOrgKey(), LEN_ORG_KEY);
		rec.putNumber(vo.getContCnt(), LEN_CONT_CNT);
		rec.putNumber(vo.getPremAmt(), LEN_PREM_AMT);
		rec.putNumber(vo.getSumAssuredAmt(), LEN_SUM_ASSURED_AMT);
		rec.putNumber(vo.getPersistMm(), LEN_PERSIST_MM);
		rec.putText(vo.getLapseYn(), LEN_LAPSE_YN);
		rec.putText(vo.getContNm(), LEN_CONT_NM);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public FtFactContractVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		FtFactContractVO vo = new FtFactContractVO();
		vo.setFactContNo(rec.getText(LEN_FACT_CONT_NO));
		vo.setBaseDt(rec.getText(LEN_BASE_DT));
		vo.setContNo(rec.getText(LEN_CONT_NO));
		vo.setProdKey(rec.getText(LEN_PROD_KEY));
		vo.setOrgKey(rec.getText(LEN_ORG_KEY));
		vo.setContCnt(rec.getNumber(LEN_CONT_CNT));
		vo.setPremAmt(rec.getNumber(LEN_PREM_AMT));
		vo.setSumAssuredAmt(rec.getNumber(LEN_SUM_ASSURED_AMT));
		vo.setPersistMm(rec.getNumber(LEN_PERSIST_MM));
		vo.setLapseYn(rec.getText(LEN_LAPSE_YN));
		vo.setContNm(rec.getText(LEN_CONT_NM));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<FtFactContractVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (FtFactContractVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<FtFactContractVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<FtFactContractVO> list = new ArrayList<FtFactContractVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				FtFactContractVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(FtFactContractVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getPremAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<FtFactContractVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
