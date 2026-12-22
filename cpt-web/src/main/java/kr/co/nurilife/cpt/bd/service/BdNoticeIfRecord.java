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
 * @Class Name : BdNoticeIfRecord.java
 * @Description : 공지사항 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.06     서준호         최초생성
 * @ 2019.07.15     장혜린         CSR-2019-0606 화면 항목 변경
 * @ 2022.11.09     신미경         CSR-2022-0587 성능 개선(인덱스 힌트 추가)
 * @ 2022.11.19     장혜린         CSR-2022-0256 화면 항목 변경
 * @ 2024.08.28     신미경         CSR-2024-0389 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class BdNoticeIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CPTB015";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 666;

	private static final int LEN_GUBUN = 1;
	/** 공지번호 */
	private static final int LEN_NOTICE_NO = 14;
	/** 공지제목 */
	private static final int LEN_NOTICE_NM = 200;
	/** 공지내용 */
	private static final int LEN_NOTICE_CN = 200;
	/** 공지유형 */
	private static final int LEN_NOTICE_TYPE_CD = 2;
	/** 게시시작일자 */
	private static final int LEN_START_DT = 8;
	/** 게시종료일자 */
	private static final int LEN_END_DT = 8;
	/** 조회수 */
	private static final int LEN_VIEW_CNT = 9;
	/** 상단고정여부 */
	private static final int LEN_TOP_YN = 1;
	/** 팝업여부 */
	private static final int LEN_POPUP_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(BdNoticeVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getNoticeNo(), LEN_NOTICE_NO);
		rec.putText(vo.getNoticeNm(), LEN_NOTICE_NM);
		rec.putText(vo.getNoticeCn(), LEN_NOTICE_CN);
		rec.putText(vo.getNoticeTypeCd(), LEN_NOTICE_TYPE_CD);
		rec.putText(vo.getStartDt(), LEN_START_DT);
		rec.putText(vo.getEndDt(), LEN_END_DT);
		rec.putNumber(vo.getViewCnt(), LEN_VIEW_CNT);
		rec.putText(vo.getTopYn(), LEN_TOP_YN);
		rec.putText(vo.getPopupYn(), LEN_POPUP_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public BdNoticeVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		BdNoticeVO vo = new BdNoticeVO();
		vo.setNoticeNo(rec.getText(LEN_NOTICE_NO));
		vo.setNoticeNm(rec.getText(LEN_NOTICE_NM));
		vo.setNoticeCn(rec.getText(LEN_NOTICE_CN));
		vo.setNoticeTypeCd(rec.getText(LEN_NOTICE_TYPE_CD));
		vo.setStartDt(rec.getText(LEN_START_DT));
		vo.setEndDt(rec.getText(LEN_END_DT));
		vo.setViewCnt(rec.getNumber(LEN_VIEW_CNT));
		vo.setTopYn(rec.getText(LEN_TOP_YN));
		vo.setPopupYn(rec.getText(LEN_POPUP_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<BdNoticeVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (BdNoticeVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<BdNoticeVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<BdNoticeVO> list = new ArrayList<BdNoticeVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				BdNoticeVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(BdNoticeVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<BdNoticeVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
