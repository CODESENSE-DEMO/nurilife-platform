package kr.co.nurilife.cpt.my.service;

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
 * @Class Name : MyCertIssueIfRecord.java
 * @Description : 증명서발급 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     권혁진         최초생성
 * @ 2019.04.15     박지영         CSR-2019-0018 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class MyCertIssueIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CPTM005";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 436;

	private static final int LEN_GUBUN = 1;
	/** 발급번호 */
	private static final int LEN_CERT_NO = 20;
	/** 계약번호 */
	private static final int LEN_CONT_NO = 14;
	/** 회원명 */
	private static final int LEN_MEMBER_NM = 50;
	/** 증명서종류 */
	private static final int LEN_CERT_TYPE_CD = 2;
	/** 발급일자 */
	private static final int LEN_ISSUE_DT = 8;
	/** 발급부수 */
	private static final int LEN_ISSUE_CNT = 3;
	/** 유효기한일자 */
	private static final int LEN_EXPIRE_DT = 8;
	/** 제출처명 */
	private static final int LEN_SUBMIT_ORG_NM = 100;
	/** 영문여부 */
	private static final int LEN_ENGLISH_YN = 1;
	/** 수수료금액 */
	private static final int LEN_FEE_AMT = 7;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(MyCertIssueVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getCertNo(), LEN_CERT_NO);
		rec.putText(vo.getContNo(), LEN_CONT_NO);
		rec.putText(vo.getMemberNm(), LEN_MEMBER_NM);
		rec.putText(vo.getCertTypeCd(), LEN_CERT_TYPE_CD);
		rec.putText(vo.getIssueDt(), LEN_ISSUE_DT);
		rec.putNumber(vo.getIssueCnt(), LEN_ISSUE_CNT);
		rec.putText(vo.getExpireDt(), LEN_EXPIRE_DT);
		rec.putText(vo.getSubmitOrgNm(), LEN_SUBMIT_ORG_NM);
		rec.putText(vo.getEnglishYn(), LEN_ENGLISH_YN);
		rec.putNumber(vo.getFeeAmt(), LEN_FEE_AMT);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public MyCertIssueVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		MyCertIssueVO vo = new MyCertIssueVO();
		vo.setCertNo(rec.getText(LEN_CERT_NO));
		vo.setContNo(rec.getText(LEN_CONT_NO));
		vo.setMemberNm(rec.getText(LEN_MEMBER_NM));
		vo.setCertTypeCd(rec.getText(LEN_CERT_TYPE_CD));
		vo.setIssueDt(rec.getText(LEN_ISSUE_DT));
		vo.setIssueCnt(rec.getNumber(LEN_ISSUE_CNT));
		vo.setExpireDt(rec.getText(LEN_EXPIRE_DT));
		vo.setSubmitOrgNm(rec.getText(LEN_SUBMIT_ORG_NM));
		vo.setEnglishYn(rec.getText(LEN_ENGLISH_YN));
		vo.setFeeAmt(rec.getNumber(LEN_FEE_AMT));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<MyCertIssueVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (MyCertIssueVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<MyCertIssueVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<MyCertIssueVO> list = new ArrayList<MyCertIssueVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				MyCertIssueVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(MyCertIssueVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getFeeAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<MyCertIssueVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
