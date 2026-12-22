package kr.co.nurilife.cpt.mb.service;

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
 * @Class Name : MbTermsAgreeIfRecord.java
 * @Description : 약관동의 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     정수진         최초생성
 * @ 2019.09.28     김성훈         CSR-2019-0855 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class MbTermsAgreeIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CPTM002";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 337;

	private static final int LEN_GUBUN = 1;
	/** 동의번호 */
	private static final int LEN_AGREE_NO = 14;
	/** 회원번호 */
	private static final int LEN_MEMBER_NO = 14;
	/** 회원명 */
	private static final int LEN_MEMBER_NM = 50;
	/** 약관코드 */
	private static final int LEN_TERMS_CD = 6;
	/** 약관버전 */
	private static final int LEN_TERMS_VER = 10;
	/** 동의일자 */
	private static final int LEN_AGREE_DT = 8;
	/** 만료일자 */
	private static final int LEN_EXPIRE_DT = 8;
	/** 필수여부 */
	private static final int LEN_REQUIRED_YN = 1;
	/** 동의여부 */
	private static final int LEN_AGREE_YN = 1;
	/** 동의채널 */
	private static final int LEN_CHANNEL_CD = 2;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(MbTermsAgreeVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getAgreeNo(), LEN_AGREE_NO);
		rec.putText(vo.getMemberNo(), LEN_MEMBER_NO);
		rec.putText(vo.getMemberNm(), LEN_MEMBER_NM);
		rec.putText(vo.getTermsCd(), LEN_TERMS_CD);
		rec.putText(vo.getTermsVer(), LEN_TERMS_VER);
		rec.putText(vo.getAgreeDt(), LEN_AGREE_DT);
		rec.putText(vo.getExpireDt(), LEN_EXPIRE_DT);
		rec.putText(vo.getRequiredYn(), LEN_REQUIRED_YN);
		rec.putText(vo.getAgreeYn(), LEN_AGREE_YN);
		rec.putText(vo.getChannelCd(), LEN_CHANNEL_CD);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public MbTermsAgreeVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		MbTermsAgreeVO vo = new MbTermsAgreeVO();
		vo.setAgreeNo(rec.getText(LEN_AGREE_NO));
		vo.setMemberNo(rec.getText(LEN_MEMBER_NO));
		vo.setMemberNm(rec.getText(LEN_MEMBER_NM));
		vo.setTermsCd(rec.getText(LEN_TERMS_CD));
		vo.setTermsVer(rec.getText(LEN_TERMS_VER));
		vo.setAgreeDt(rec.getText(LEN_AGREE_DT));
		vo.setExpireDt(rec.getText(LEN_EXPIRE_DT));
		vo.setRequiredYn(rec.getText(LEN_REQUIRED_YN));
		vo.setAgreeYn(rec.getText(LEN_AGREE_YN));
		vo.setChannelCd(rec.getText(LEN_CHANNEL_CD));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<MbTermsAgreeVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (MbTermsAgreeVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<MbTermsAgreeVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<MbTermsAgreeVO> list = new ArrayList<MbTermsAgreeVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				MbTermsAgreeVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(MbTermsAgreeVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<MbTermsAgreeVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
