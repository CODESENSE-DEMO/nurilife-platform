package kr.co.nurilife.sfa.ld.service;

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
 * @Class Name : LdLeadIfRecord.java
 * @Description : 가망고객 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.02     신미경         최초생성
 * @ 2020.02.13     조은비         CSR-2020-0129 컬럼 추가에 따른 수정
 * @ 2021.06.09     조은비         CSR-2021-0653 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class LdLeadIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAL001";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 352;

	private static final int LEN_GUBUN = 1;
	/** 가망고객번호 */
	private static final int LEN_LEAD_NO = 14;
	/** 가망고객명 */
	private static final int LEN_LEAD_NM = 50;
	/** 휴대폰번호 */
	private static final int LEN_MOBILE_NO = 20;
	/** 생년월일 */
	private static final int LEN_BIRTH_DT = 8;
	/** 성별 */
	private static final int LEN_SEX_CD = 1;
	/** 유입경로 */
	private static final int LEN_SOURCE_CD = 2;
	/** 관심상품 */
	private static final int LEN_INTEREST_PROD_CD = 5;
	/** 예상보험료금액 */
	private static final int LEN_EXPECT_PREM_AMT = 12;
	/** 담당설계사 */
	private static final int LEN_AGENT_CD = 8;
	/** 마케팅동의여부 */
	private static final int LEN_AGREE_YN = 1;
	/** 동의만료일자 */
	private static final int LEN_AGREE_EXPIRE_DT = 8;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(LdLeadVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getLeadNo(), LEN_LEAD_NO);
		rec.putText(vo.getLeadNm(), LEN_LEAD_NM);
		rec.putText(vo.getMobileNo(), LEN_MOBILE_NO);
		rec.putText(vo.getBirthDt(), LEN_BIRTH_DT);
		rec.putText(vo.getSexCd(), LEN_SEX_CD);
		rec.putText(vo.getSourceCd(), LEN_SOURCE_CD);
		rec.putText(vo.getInterestProdCd(), LEN_INTEREST_PROD_CD);
		rec.putNumber(vo.getExpectPremAmt(), LEN_EXPECT_PREM_AMT);
		rec.putText(vo.getAgentCd(), LEN_AGENT_CD);
		rec.putText(vo.getAgreeYn(), LEN_AGREE_YN);
		rec.putText(vo.getAgreeExpireDt(), LEN_AGREE_EXPIRE_DT);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public LdLeadVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		LdLeadVO vo = new LdLeadVO();
		vo.setLeadNo(rec.getText(LEN_LEAD_NO));
		vo.setLeadNm(rec.getText(LEN_LEAD_NM));
		vo.setMobileNo(rec.getText(LEN_MOBILE_NO));
		vo.setBirthDt(rec.getText(LEN_BIRTH_DT));
		vo.setSexCd(rec.getText(LEN_SEX_CD));
		vo.setSourceCd(rec.getText(LEN_SOURCE_CD));
		vo.setInterestProdCd(rec.getText(LEN_INTEREST_PROD_CD));
		vo.setExpectPremAmt(rec.getNumber(LEN_EXPECT_PREM_AMT));
		vo.setAgentCd(rec.getText(LEN_AGENT_CD));
		vo.setAgreeYn(rec.getText(LEN_AGREE_YN));
		vo.setAgreeExpireDt(rec.getText(LEN_AGREE_EXPIRE_DT));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<LdLeadVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (LdLeadVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<LdLeadVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<LdLeadVO> list = new ArrayList<LdLeadVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				LdLeadVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(LdLeadVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getExpectPremAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<LdLeadVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
