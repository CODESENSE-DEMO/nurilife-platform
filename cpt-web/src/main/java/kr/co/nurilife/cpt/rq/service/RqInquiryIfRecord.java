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
 * @Class Name : RqInquiryIfRecord.java
 * @Description : 온라인문의 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     윤태식         최초생성
 * @ 2019.04.03     윤태식         CSR-2019-0776 성능 개선(인덱스 힌트 추가)
 * @ 2023.09.02     오지은         CSR-2023-0458 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RqInquiryIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CPTR010";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 923;

	private static final int LEN_GUBUN = 1;
	/** 문의번호 */
	private static final int LEN_INQUIRY_NO = 14;
	/** 회원번호 */
	private static final int LEN_MEMBER_NO = 14;
	/** 회원명 */
	private static final int LEN_MEMBER_NM = 50;
	/** 문의유형 */
	private static final int LEN_INQUIRY_TYPE_CD = 2;
	/** 문의제목 */
	private static final int LEN_INQUIRY_NM = 200;
	/** 문의내용 */
	private static final int LEN_INQUIRY_CN = 200;
	/** 문의일자 */
	private static final int LEN_INQUIRY_DT = 8;
	/** 답변일자 */
	private static final int LEN_ANSWER_DT = 8;
	/** 답변내용 */
	private static final int LEN_ANSWER_CN = 200;
	/** 만족도점수 */
	private static final int LEN_SATISFY_SCORE = 3;
	/** 비밀글여부 */
	private static final int LEN_SECRET_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(RqInquiryVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getInquiryNo(), LEN_INQUIRY_NO);
		rec.putText(vo.getMemberNo(), LEN_MEMBER_NO);
		rec.putText(vo.getMemberNm(), LEN_MEMBER_NM);
		rec.putText(vo.getInquiryTypeCd(), LEN_INQUIRY_TYPE_CD);
		rec.putText(vo.getInquiryNm(), LEN_INQUIRY_NM);
		rec.putText(vo.getInquiryCn(), LEN_INQUIRY_CN);
		rec.putText(vo.getInquiryDt(), LEN_INQUIRY_DT);
		rec.putText(vo.getAnswerDt(), LEN_ANSWER_DT);
		rec.putText(vo.getAnswerCn(), LEN_ANSWER_CN);
		rec.putNumber(vo.getSatisfyScore(), LEN_SATISFY_SCORE);
		rec.putText(vo.getSecretYn(), LEN_SECRET_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public RqInquiryVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		RqInquiryVO vo = new RqInquiryVO();
		vo.setInquiryNo(rec.getText(LEN_INQUIRY_NO));
		vo.setMemberNo(rec.getText(LEN_MEMBER_NO));
		vo.setMemberNm(rec.getText(LEN_MEMBER_NM));
		vo.setInquiryTypeCd(rec.getText(LEN_INQUIRY_TYPE_CD));
		vo.setInquiryNm(rec.getText(LEN_INQUIRY_NM));
		vo.setInquiryCn(rec.getText(LEN_INQUIRY_CN));
		vo.setInquiryDt(rec.getText(LEN_INQUIRY_DT));
		vo.setAnswerDt(rec.getText(LEN_ANSWER_DT));
		vo.setAnswerCn(rec.getText(LEN_ANSWER_CN));
		vo.setSatisfyScore(rec.getNumber(LEN_SATISFY_SCORE));
		vo.setSecretYn(rec.getText(LEN_SECRET_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<RqInquiryVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (RqInquiryVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<RqInquiryVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<RqInquiryVO> list = new ArrayList<RqInquiryVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				RqInquiryVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(RqInquiryVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<RqInquiryVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
