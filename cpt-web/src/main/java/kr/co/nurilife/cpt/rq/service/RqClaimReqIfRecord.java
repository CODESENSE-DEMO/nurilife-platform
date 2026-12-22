package kr.co.nurilife.cpt.rq.service;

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
 * @Class Name : RqClaimReqIfRecord.java
 * @Description : 보험금청구 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     정수진         최초생성
 * @ 2021.01.28     이정민         CSR-2021-0047 검색조건 기본값 변경
 * @ 2024.06.19     이정민         CSR-2024-0884 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RqClaimReqIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CPTR007";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 476;

	private static final int LEN_GUBUN = 1;
	/** 청구번호 */
	private static final int LEN_CLAIM_REQ_NO = 14;
	/** 계약번호 */
	private static final int LEN_CONT_NO = 14;
	/** 회원번호 */
	private static final int LEN_MEMBER_NO = 14;
	/** 피보험자명 */
	private static final int LEN_INSURED_NM = 50;
	/** 사고일자 */
	private static final int LEN_ACCIDENT_DT = 8;
	/** 청구유형 */
	private static final int LEN_CLAIM_TYPE_CD = 2;
	/** 의료기관명 */
	private static final int LEN_HOSPITAL_NM = 100;
	/** 질병코드 */
	private static final int LEN_DISEASE_CD = 6;
	/** 청구금액 */
	private static final int LEN_CLAIM_AMT = 13;
	/** 접수일자 */
	private static final int LEN_RECEIVE_DT = 8;
	/** 지급은행 */
	private static final int LEN_BANK_CD = 3;
	/** 지급계좌번호 */
	private static final int LEN_ACCT_NO = 20;
	/** 간편청구여부 */
	private static final int LEN_SIMPLE_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(RqClaimReqVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getClaimReqNo(), LEN_CLAIM_REQ_NO);
		rec.putText(vo.getContNo(), LEN_CONT_NO);
		rec.putText(vo.getMemberNo(), LEN_MEMBER_NO);
		rec.putText(vo.getInsuredNm(), LEN_INSURED_NM);
		rec.putText(vo.getAccidentDt(), LEN_ACCIDENT_DT);
		rec.putText(vo.getClaimTypeCd(), LEN_CLAIM_TYPE_CD);
		rec.putText(vo.getHospitalNm(), LEN_HOSPITAL_NM);
		rec.putText(vo.getDiseaseCd(), LEN_DISEASE_CD);
		rec.putNumber(vo.getClaimAmt(), LEN_CLAIM_AMT);
		rec.putText(vo.getReceiveDt(), LEN_RECEIVE_DT);
		rec.putText(vo.getBankCd(), LEN_BANK_CD);
		rec.putText(vo.getAcctNo(), LEN_ACCT_NO);
		rec.putText(vo.getSimpleYn(), LEN_SIMPLE_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public RqClaimReqVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		RqClaimReqVO vo = new RqClaimReqVO();
		vo.setClaimReqNo(rec.getText(LEN_CLAIM_REQ_NO));
		vo.setContNo(rec.getText(LEN_CONT_NO));
		vo.setMemberNo(rec.getText(LEN_MEMBER_NO));
		vo.setInsuredNm(rec.getText(LEN_INSURED_NM));
		vo.setAccidentDt(rec.getText(LEN_ACCIDENT_DT));
		vo.setClaimTypeCd(rec.getText(LEN_CLAIM_TYPE_CD));
		vo.setHospitalNm(rec.getText(LEN_HOSPITAL_NM));
		vo.setDiseaseCd(rec.getText(LEN_DISEASE_CD));
		vo.setClaimAmt(rec.getNumber(LEN_CLAIM_AMT));
		vo.setReceiveDt(rec.getText(LEN_RECEIVE_DT));
		vo.setBankCd(rec.getText(LEN_BANK_CD));
		vo.setAcctNo(rec.getText(LEN_ACCT_NO));
		vo.setSimpleYn(rec.getText(LEN_SIMPLE_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<RqClaimReqVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (RqClaimReqVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<RqClaimReqVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<RqClaimReqVO> list = new ArrayList<RqClaimReqVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				RqClaimReqVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(RqClaimReqVO vo) {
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
	public byte[] toFile(List<RqClaimReqVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
