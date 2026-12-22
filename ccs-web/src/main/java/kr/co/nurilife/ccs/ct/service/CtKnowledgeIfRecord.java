package kr.co.nurilife.ccs.ct.service;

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
 * @Class Name : CtKnowledgeIfRecord.java
 * @Description : 지식정보 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.01     최동욱         최초생성
 * @ 2021.11.05     황보람         CSR-2021-0833 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CtKnowledgeIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSC012";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 692;

	private static final int LEN_GUBUN = 1;
	/** 지식번호 */
	private static final int LEN_KNOW_NO = 14;
	/** 지식제목 */
	private static final int LEN_KNOW_NM = 200;
	/** 분류 */
	private static final int LEN_CATEGORY_CD = 2;
	/** 지식내용 */
	private static final int LEN_KNOW_CN = 200;
	/** 작성자ID */
	private static final int LEN_WRITER_ID = 20;
	/** 작성일자 */
	private static final int LEN_WRITE_DT = 8;
	/** 만료일자 */
	private static final int LEN_EXPIRE_DT = 8;
	/** 조회수 */
	private static final int LEN_VIEW_CNT = 9;
	/** 추천수 */
	private static final int LEN_RECOMMEND_CNT = 7;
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
	public byte[] format(CtKnowledgeVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getKnowNo(), LEN_KNOW_NO);
		rec.putText(vo.getKnowNm(), LEN_KNOW_NM);
		rec.putText(vo.getCategoryCd(), LEN_CATEGORY_CD);
		rec.putText(vo.getKnowCn(), LEN_KNOW_CN);
		rec.putText(vo.getWriterId(), LEN_WRITER_ID);
		rec.putText(vo.getWriteDt(), LEN_WRITE_DT);
		rec.putText(vo.getExpireDt(), LEN_EXPIRE_DT);
		rec.putNumber(vo.getViewCnt(), LEN_VIEW_CNT);
		rec.putNumber(vo.getRecommendCnt(), LEN_RECOMMEND_CNT);
		rec.putText(vo.getOpenYn(), LEN_OPEN_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public CtKnowledgeVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		CtKnowledgeVO vo = new CtKnowledgeVO();
		vo.setKnowNo(rec.getText(LEN_KNOW_NO));
		vo.setKnowNm(rec.getText(LEN_KNOW_NM));
		vo.setCategoryCd(rec.getText(LEN_CATEGORY_CD));
		vo.setKnowCn(rec.getText(LEN_KNOW_CN));
		vo.setWriterId(rec.getText(LEN_WRITER_ID));
		vo.setWriteDt(rec.getText(LEN_WRITE_DT));
		vo.setExpireDt(rec.getText(LEN_EXPIRE_DT));
		vo.setViewCnt(rec.getNumber(LEN_VIEW_CNT));
		vo.setRecommendCnt(rec.getNumber(LEN_RECOMMEND_CNT));
		vo.setOpenYn(rec.getText(LEN_OPEN_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<CtKnowledgeVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (CtKnowledgeVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<CtKnowledgeVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<CtKnowledgeVO> list = new ArrayList<CtKnowledgeVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				CtKnowledgeVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(CtKnowledgeVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<CtKnowledgeVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
