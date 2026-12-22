package kr.co.nurilife.ccs.vc.service;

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
 * @Class Name : VcDisputeIfRecord.java
 * @Description : 분쟁조정 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.08     임재현         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class VcDisputeIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSV006";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 347;

	private static final int LEN_GUBUN = 1;
	/** 분쟁번호 */
	private static final int LEN_DISPUTE_NO = 14;
	/** 민원번호 */
	private static final int LEN_COMPLAINT_NO = 14;
	/** 신청일자 */
	private static final int LEN_APPLY_DT = 8;
	/** 신청인명 */
	private static final int LEN_APPLICANT_NM = 50;
	/** 분쟁유형 */
	private static final int LEN_DISPUTE_TYPE_CD = 2;
	/** 청구금액 */
	private static final int LEN_CLAIM_AMT = 13;
	/** 조정금액 */
	private static final int LEN_MEDIATE_AMT = 13;
	/** 조정일자 */
	private static final int LEN_MEDIATE_DT = 8;
	/** 수락여부 */
	private static final int LEN_ACCEPT_YN = 1;
	/** 소송진행여부 */
	private static final int LEN_LAWSUIT_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(VcDisputeVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getDisputeNo(), LEN_DISPUTE_NO);
		rec.putText(vo.getComplaintNo(), LEN_COMPLAINT_NO);
		rec.putText(vo.getApplyDt(), LEN_APPLY_DT);
		rec.putText(vo.getApplicantNm(), LEN_APPLICANT_NM);
		rec.putText(vo.getDisputeTypeCd(), LEN_DISPUTE_TYPE_CD);
		rec.putNumber(vo.getClaimAmt(), LEN_CLAIM_AMT);
		rec.putNumber(vo.getMediateAmt(), LEN_MEDIATE_AMT);
		rec.putText(vo.getMediateDt(), LEN_MEDIATE_DT);
		rec.putText(vo.getAcceptYn(), LEN_ACCEPT_YN);
		rec.putText(vo.getLawsuitYn(), LEN_LAWSUIT_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public VcDisputeVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		VcDisputeVO vo = new VcDisputeVO();
		vo.setDisputeNo(rec.getText(LEN_DISPUTE_NO));
		vo.setComplaintNo(rec.getText(LEN_COMPLAINT_NO));
		vo.setApplyDt(rec.getText(LEN_APPLY_DT));
		vo.setApplicantNm(rec.getText(LEN_APPLICANT_NM));
		vo.setDisputeTypeCd(rec.getText(LEN_DISPUTE_TYPE_CD));
		vo.setClaimAmt(rec.getNumber(LEN_CLAIM_AMT));
		vo.setMediateAmt(rec.getNumber(LEN_MEDIATE_AMT));
		vo.setMediateDt(rec.getText(LEN_MEDIATE_DT));
		vo.setAcceptYn(rec.getText(LEN_ACCEPT_YN));
		vo.setLawsuitYn(rec.getText(LEN_LAWSUIT_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<VcDisputeVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (VcDisputeVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<VcDisputeVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<VcDisputeVO> list = new ArrayList<VcDisputeVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				VcDisputeVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(VcDisputeVO vo) {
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
	public byte[] toFile(List<VcDisputeVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
