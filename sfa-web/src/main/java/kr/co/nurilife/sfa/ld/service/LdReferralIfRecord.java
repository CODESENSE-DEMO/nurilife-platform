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
 * @Class Name : LdReferralIfRecord.java
 * @Description : 소개 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.27     황보람         최초생성
 * @ 2020.12.15     정수진         CSR-2020-0119 정렬순서 변경
 * @ 2022.04.08     최동욱         CSR-2022-0047 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class LdReferralIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAL002";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 388;

	private static final int LEN_GUBUN = 1;
	/** 소개번호 */
	private static final int LEN_REFER_NO = 14;
	/** 소개자고객번호 */
	private static final int LEN_REFERRER_NO = 10;
	/** 소개자명 */
	private static final int LEN_REFERRER_NM = 50;
	/** 피소개자명 */
	private static final int LEN_TARGET_NM = 50;
	/** 피소개자휴대폰 */
	private static final int LEN_TARGET_MOBILE_NO = 20;
	/** 소개일자 */
	private static final int LEN_REFER_DT = 8;
	/** 관계 */
	private static final int LEN_REL_CD = 2;
	/** 사례금액 */
	private static final int LEN_REWARD_AMT = 10;
	/** 체결여부 */
	private static final int LEN_CONTRACT_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(LdReferralVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getReferNo(), LEN_REFER_NO);
		rec.putText(vo.getReferrerNo(), LEN_REFERRER_NO);
		rec.putText(vo.getReferrerNm(), LEN_REFERRER_NM);
		rec.putText(vo.getTargetNm(), LEN_TARGET_NM);
		rec.putText(vo.getTargetMobileNo(), LEN_TARGET_MOBILE_NO);
		rec.putText(vo.getReferDt(), LEN_REFER_DT);
		rec.putText(vo.getRelCd(), LEN_REL_CD);
		rec.putNumber(vo.getRewardAmt(), LEN_REWARD_AMT);
		rec.putText(vo.getContractYn(), LEN_CONTRACT_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public LdReferralVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		LdReferralVO vo = new LdReferralVO();
		vo.setReferNo(rec.getText(LEN_REFER_NO));
		vo.setReferrerNo(rec.getText(LEN_REFERRER_NO));
		vo.setReferrerNm(rec.getText(LEN_REFERRER_NM));
		vo.setTargetNm(rec.getText(LEN_TARGET_NM));
		vo.setTargetMobileNo(rec.getText(LEN_TARGET_MOBILE_NO));
		vo.setReferDt(rec.getText(LEN_REFER_DT));
		vo.setRelCd(rec.getText(LEN_REL_CD));
		vo.setRewardAmt(rec.getNumber(LEN_REWARD_AMT));
		vo.setContractYn(rec.getText(LEN_CONTRACT_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<LdReferralVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (LdReferralVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<LdReferralVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<LdReferralVO> list = new ArrayList<LdReferralVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				LdReferralVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(LdReferralVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getRewardAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<LdReferralVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
