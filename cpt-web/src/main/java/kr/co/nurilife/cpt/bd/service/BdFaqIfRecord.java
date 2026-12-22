package kr.co.nurilife.cpt.bd.service;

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
 * @Class Name : BdFaqIfRecord.java
 * @Description : 자주묻는질문 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     윤태식         최초생성
 * @ 2020.06.07     오지은         CSR-2020-0427 성능 개선(인덱스 힌트 추가)
 * @ 2022.11.24     김성훈         CSR-2022-0586 페이징 오류 수정
 * @ 2023.03.11     김성훈         CSR-2023-0719 페이징 오류 수정
 * @ 2024.12.21     강민호         CSR-2024-0166 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class BdFaqIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CPTB016";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 668;

	private static final int LEN_GUBUN = 1;
	/** FAQ번호 */
	private static final int LEN_FAQ_NO = 14;
	/** 질문 */
	private static final int LEN_FAQ_NM = 200;
	/** 답변 */
	private static final int LEN_ANSWER_CN = 200;
	/** 분류 */
	private static final int LEN_CATEGORY_CD = 2;
	/** 정렬순서 */
	private static final int LEN_SORT_ORDR = 4;
	/** 조회수 */
	private static final int LEN_VIEW_CNT = 9;
	/** 도움됨수 */
	private static final int LEN_HELPFUL_CNT = 7;
	/** 게시일자 */
	private static final int LEN_APPLY_DT = 8;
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
	public byte[] format(BdFaqVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getFaqNo(), LEN_FAQ_NO);
		rec.putText(vo.getFaqNm(), LEN_FAQ_NM);
		rec.putText(vo.getAnswerCn(), LEN_ANSWER_CN);
		rec.putText(vo.getCategoryCd(), LEN_CATEGORY_CD);
		rec.putNumber(vo.getSortOrdr(), LEN_SORT_ORDR);
		rec.putNumber(vo.getViewCnt(), LEN_VIEW_CNT);
		rec.putNumber(vo.getHelpfulCnt(), LEN_HELPFUL_CNT);
		rec.putText(vo.getApplyDt(), LEN_APPLY_DT);
		rec.putText(vo.getOpenYn(), LEN_OPEN_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public BdFaqVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		BdFaqVO vo = new BdFaqVO();
		vo.setFaqNo(rec.getText(LEN_FAQ_NO));
		vo.setFaqNm(rec.getText(LEN_FAQ_NM));
		vo.setAnswerCn(rec.getText(LEN_ANSWER_CN));
		vo.setCategoryCd(rec.getText(LEN_CATEGORY_CD));
		vo.setSortOrdr(rec.getNumber(LEN_SORT_ORDR));
		vo.setViewCnt(rec.getNumber(LEN_VIEW_CNT));
		vo.setHelpfulCnt(rec.getNumber(LEN_HELPFUL_CNT));
		vo.setApplyDt(rec.getText(LEN_APPLY_DT));
		vo.setOpenYn(rec.getText(LEN_OPEN_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<BdFaqVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (BdFaqVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<BdFaqVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<BdFaqVO> list = new ArrayList<BdFaqVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				BdFaqVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(BdFaqVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<BdFaqVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
