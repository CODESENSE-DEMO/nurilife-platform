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
 * @Class Name : FtFactClaimIfRecord.java
 * @Description : 보험금팩트 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.12     임재현         최초생성
 * @ 2019.10.18     이정민         CSR-2019-0277 금감원 지적사항 반영
 * @ 2020.11.10     강민호         CSR-2020-0653 정렬순서 변경
 * @ 2021.01.18     윤태식         CSR-2021-0688 권한 체크 추가
 * @ 2022.06.11     정수진         CSR-2022-0701 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class FtFactClaimIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "DWSF008";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 439;

	private static final int LEN_GUBUN = 1;
	/** 팩트번호 */
	private static final int LEN_FACT_CLAIM_NO = 20;
	/** 기준일자 */
	private static final int LEN_BASE_DT = 8;
	/** 청구번호 */
	private static final int LEN_CLAIM_NO = 14;
	/** 상품키 */
	private static final int LEN_PROD_KEY = 14;
	/** 청구명 */
	private static final int LEN_CLAIM_NM = 100;
	/** 청구건수 */
	private static final int LEN_CLAIM_CNT = 9;
	/** 청구금액 */
	private static final int LEN_CLAIM_AMT = 15;
	/** 지급금액 */
	private static final int LEN_PAY_AMT = 15;
	/** 부지급금액 */
	private static final int LEN_REJECT_AMT = 15;
	/** 처리일수 */
	private static final int LEN_PROC_DAYS = 5;
	/** 조사여부 */
	private static final int LEN_SURVEY_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(FtFactClaimVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getFactClaimNo(), LEN_FACT_CLAIM_NO);
		rec.putText(vo.getBaseDt(), LEN_BASE_DT);
		rec.putText(vo.getClaimNo(), LEN_CLAIM_NO);
		rec.putText(vo.getProdKey(), LEN_PROD_KEY);
		rec.putText(vo.getClaimNm(), LEN_CLAIM_NM);
		rec.putNumber(vo.getClaimCnt(), LEN_CLAIM_CNT);
		rec.putNumber(vo.getClaimAmt(), LEN_CLAIM_AMT);
		rec.putNumber(vo.getPayAmt(), LEN_PAY_AMT);
		rec.putNumber(vo.getRejectAmt(), LEN_REJECT_AMT);
		rec.putNumber(vo.getProcDays(), LEN_PROC_DAYS);
		rec.putText(vo.getSurveyYn(), LEN_SURVEY_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public FtFactClaimVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		FtFactClaimVO vo = new FtFactClaimVO();
		vo.setFactClaimNo(rec.getText(LEN_FACT_CLAIM_NO));
		vo.setBaseDt(rec.getText(LEN_BASE_DT));
		vo.setClaimNo(rec.getText(LEN_CLAIM_NO));
		vo.setProdKey(rec.getText(LEN_PROD_KEY));
		vo.setClaimNm(rec.getText(LEN_CLAIM_NM));
		vo.setClaimCnt(rec.getNumber(LEN_CLAIM_CNT));
		vo.setClaimAmt(rec.getNumber(LEN_CLAIM_AMT));
		vo.setPayAmt(rec.getNumber(LEN_PAY_AMT));
		vo.setRejectAmt(rec.getNumber(LEN_REJECT_AMT));
		vo.setProcDays(rec.getNumber(LEN_PROC_DAYS));
		vo.setSurveyYn(rec.getText(LEN_SURVEY_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<FtFactClaimVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (FtFactClaimVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<FtFactClaimVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<FtFactClaimVO> list = new ArrayList<FtFactClaimVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				FtFactClaimVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(FtFactClaimVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getClaimAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<FtFactClaimVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
