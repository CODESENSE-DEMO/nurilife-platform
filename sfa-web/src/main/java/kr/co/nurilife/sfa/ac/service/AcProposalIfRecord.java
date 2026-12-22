package kr.co.nurilife.sfa.ac.service;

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
 * @Class Name : AcProposalIfRecord.java
 * @Description : 가입설계 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.08     장혜린         최초생성
 * @ 2022.02.06     강민호         CSR-2022-0151 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class AcProposalIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAA005";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 356;

	private static final int LEN_GUBUN = 1;
	/** 설계번호 */
	private static final int LEN_PROPOSAL_NO = 14;
	/** 설계사코드 */
	private static final int LEN_AGENT_CD = 8;
	/** 고객번호 */
	private static final int LEN_CUST_NO = 10;
	/** 고객명 */
	private static final int LEN_CUST_NM = 50;
	/** 상품코드 */
	private static final int LEN_PROD_CD = 5;
	/** 설계일자 */
	private static final int LEN_PROPOSAL_DT = 8;
	/** 유효종료일자 */
	private static final int LEN_VALID_END_DT = 8;
	/** 가입금액 */
	private static final int LEN_SUM_ASSURED_AMT = 15;
	/** 설계보험료금액 */
	private static final int LEN_PREMIUM_AMT = 12;
	/** 납입주기 */
	private static final int LEN_PAY_CYCLE_CD = 2;
	/** 전자서명여부 */
	private static final int LEN_SIGN_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(AcProposalVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getProposalNo(), LEN_PROPOSAL_NO);
		rec.putText(vo.getAgentCd(), LEN_AGENT_CD);
		rec.putText(vo.getCustNo(), LEN_CUST_NO);
		rec.putText(vo.getCustNm(), LEN_CUST_NM);
		rec.putText(vo.getProdCd(), LEN_PROD_CD);
		rec.putText(vo.getProposalDt(), LEN_PROPOSAL_DT);
		rec.putText(vo.getValidEndDt(), LEN_VALID_END_DT);
		rec.putNumber(vo.getSumAssuredAmt(), LEN_SUM_ASSURED_AMT);
		rec.putNumber(vo.getPremiumAmt(), LEN_PREMIUM_AMT);
		rec.putText(vo.getPayCycleCd(), LEN_PAY_CYCLE_CD);
		rec.putText(vo.getSignYn(), LEN_SIGN_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public AcProposalVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		AcProposalVO vo = new AcProposalVO();
		vo.setProposalNo(rec.getText(LEN_PROPOSAL_NO));
		vo.setAgentCd(rec.getText(LEN_AGENT_CD));
		vo.setCustNo(rec.getText(LEN_CUST_NO));
		vo.setCustNm(rec.getText(LEN_CUST_NM));
		vo.setProdCd(rec.getText(LEN_PROD_CD));
		vo.setProposalDt(rec.getText(LEN_PROPOSAL_DT));
		vo.setValidEndDt(rec.getText(LEN_VALID_END_DT));
		vo.setSumAssuredAmt(rec.getNumber(LEN_SUM_ASSURED_AMT));
		vo.setPremiumAmt(rec.getNumber(LEN_PREMIUM_AMT));
		vo.setPayCycleCd(rec.getText(LEN_PAY_CYCLE_CD));
		vo.setSignYn(rec.getText(LEN_SIGN_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<AcProposalVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (AcProposalVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<AcProposalVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<AcProposalVO> list = new ArrayList<AcProposalVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				AcProposalVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(AcProposalVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getSumAssuredAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<AcProposalVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
