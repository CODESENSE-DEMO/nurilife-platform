package kr.co.nurilife.sfa.rm.service;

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
 * @Class Name : RmRecruitIfRecord.java
 * @Description : 위촉 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     박지영         최초생성
 * @ 2021.09.10     서준호         CSR-2021-0839 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RmRecruitIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAR018";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 364;

	private static final int LEN_GUBUN = 1;
	/** 위촉번호 */
	private static final int LEN_RECRUIT_NO = 14;
	/** 설계사명 */
	private static final int LEN_AGENT_NM = 50;
	/** 휴대폰번호 */
	private static final int LEN_MOBILE_NO = 20;
	/** 소속조직 */
	private static final int LEN_ORG_CD = 6;
	/** 유치자코드 */
	private static final int LEN_RECRUITER_CD = 8;
	/** 신청일자 */
	private static final int LEN_APPLY_DT = 8;
	/** 위촉일자 */
	private static final int LEN_RECRUIT_DT = 8;
	/** 경력구분 */
	private static final int LEN_CAREER_TYPE_CD = 2;
	/** 정착지원금액 */
	private static final int LEN_SETTLE_AMT = 12;
	/** 보증금액 */
	private static final int LEN_GUARANTEE_AMT = 12;
	/** 교차모집여부 */
	private static final int LEN_CROSS_SELL_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(RmRecruitVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getRecruitNo(), LEN_RECRUIT_NO);
		rec.putText(vo.getAgentNm(), LEN_AGENT_NM);
		rec.putText(vo.getMobileNo(), LEN_MOBILE_NO);
		rec.putText(vo.getOrgCd(), LEN_ORG_CD);
		rec.putText(vo.getRecruiterCd(), LEN_RECRUITER_CD);
		rec.putText(vo.getApplyDt(), LEN_APPLY_DT);
		rec.putText(vo.getRecruitDt(), LEN_RECRUIT_DT);
		rec.putText(vo.getCareerTypeCd(), LEN_CAREER_TYPE_CD);
		rec.putNumber(vo.getSettleAmt(), LEN_SETTLE_AMT);
		rec.putNumber(vo.getGuaranteeAmt(), LEN_GUARANTEE_AMT);
		rec.putText(vo.getCrossSellYn(), LEN_CROSS_SELL_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public RmRecruitVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		RmRecruitVO vo = new RmRecruitVO();
		vo.setRecruitNo(rec.getText(LEN_RECRUIT_NO));
		vo.setAgentNm(rec.getText(LEN_AGENT_NM));
		vo.setMobileNo(rec.getText(LEN_MOBILE_NO));
		vo.setOrgCd(rec.getText(LEN_ORG_CD));
		vo.setRecruiterCd(rec.getText(LEN_RECRUITER_CD));
		vo.setApplyDt(rec.getText(LEN_APPLY_DT));
		vo.setRecruitDt(rec.getText(LEN_RECRUIT_DT));
		vo.setCareerTypeCd(rec.getText(LEN_CAREER_TYPE_CD));
		vo.setSettleAmt(rec.getNumber(LEN_SETTLE_AMT));
		vo.setGuaranteeAmt(rec.getNumber(LEN_GUARANTEE_AMT));
		vo.setCrossSellYn(rec.getText(LEN_CROSS_SELL_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<RmRecruitVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (RmRecruitVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<RmRecruitVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<RmRecruitVO> list = new ArrayList<RmRecruitVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				RmRecruitVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(RmRecruitVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getSettleAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<RmRecruitVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
