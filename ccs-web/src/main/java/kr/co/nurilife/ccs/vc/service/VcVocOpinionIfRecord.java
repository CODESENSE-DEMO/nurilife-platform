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
 * @Class Name : VcVocOpinionIfRecord.java
 * @Description : 고객의소리 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     김성훈         최초생성
 * @ 2016.06.28     김성훈         CSR-2016-0394 컬럼 추가에 따른 수정
 * @ 2016.08.08     윤태식         CSR-2016-0393 컬럼 추가에 따른 수정
 * @ 2017.11.15     김성훈         CSR-2017-0103 컬럼 추가에 따른 수정
 * @ 2023.12.18     윤태식         CSR-2023-0817 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class VcVocOpinionIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSV007";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 719;

	private static final int LEN_GUBUN = 1;
	/** 의견번호 */
	private static final int LEN_VOC_NO = 14;
	/** 접수일자 */
	private static final int LEN_RECEIVE_DT = 8;
	/** 고객명 */
	private static final int LEN_CUST_NM = 50;
	/** 의견유형 */
	private static final int LEN_VOC_TYPE_CD = 2;
	/** 의견제목 */
	private static final int LEN_VOC_NM = 200;
	/** 의견내용 */
	private static final int LEN_VOC_CN = 200;
	/** 만족도점수 */
	private static final int LEN_SATISFY_SCORE = 3;
	/** 담당부서 */
	private static final int LEN_DEPT_CD = 10;
	/** 답변일자 */
	private static final int LEN_REPLY_DT = 8;
	/** 공개여부 */
	private static final int LEN_OPEN_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(VcVocOpinionVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getVocNo(), LEN_VOC_NO);
		rec.putText(vo.getReceiveDt(), LEN_RECEIVE_DT);
		rec.putText(vo.getCustNm(), LEN_CUST_NM);
		rec.putText(vo.getVocTypeCd(), LEN_VOC_TYPE_CD);
		rec.putText(vo.getVocNm(), LEN_VOC_NM);
		rec.putText(vo.getVocCn(), LEN_VOC_CN);
		rec.putNumber(vo.getSatisfyScore(), LEN_SATISFY_SCORE);
		rec.putText(vo.getDeptCd(), LEN_DEPT_CD);
		rec.putText(vo.getReplyDt(), LEN_REPLY_DT);
		rec.putText(vo.getOpenYn(), LEN_OPEN_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public VcVocOpinionVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		VcVocOpinionVO vo = new VcVocOpinionVO();
		vo.setVocNo(rec.getText(LEN_VOC_NO));
		vo.setReceiveDt(rec.getText(LEN_RECEIVE_DT));
		vo.setCustNm(rec.getText(LEN_CUST_NM));
		vo.setVocTypeCd(rec.getText(LEN_VOC_TYPE_CD));
		vo.setVocNm(rec.getText(LEN_VOC_NM));
		vo.setVocCn(rec.getText(LEN_VOC_CN));
		vo.setSatisfyScore(rec.getNumber(LEN_SATISFY_SCORE));
		vo.setDeptCd(rec.getText(LEN_DEPT_CD));
		vo.setReplyDt(rec.getText(LEN_REPLY_DT));
		vo.setOpenYn(rec.getText(LEN_OPEN_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<VcVocOpinionVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (VcVocOpinionVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<VcVocOpinionVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<VcVocOpinionVO> list = new ArrayList<VcVocOpinionVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				VcVocOpinionVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(VcVocOpinionVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<VcVocOpinionVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
