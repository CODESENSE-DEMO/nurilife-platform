package kr.co.nurilife.dws.st.service;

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
 * @Class Name : StChangeLogIfRecord.java
 * @Description : 변경분수집 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.27     오지은         최초생성
 * @ 2019.10.18     박지영         CSR-2019-0164 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class StChangeLogIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "DWSS003";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 375;

	private static final int LEN_GUBUN = 1;
	/** 수집번호 */
	private static final int LEN_CHANGE_LOG_NO = 20;
	/** 원천테이블명 */
	private static final int LEN_SRC_TABLE_NM = 60;
	/** 수집일자 */
	private static final int LEN_CAPTURE_DT = 8;
	/** 등록건수 */
	private static final int LEN_INSERT_CNT = 12;
	/** 수정건수 */
	private static final int LEN_UPDATE_CNT = 12;
	/** 삭제건수 */
	private static final int LEN_DELETE_CNT = 12;
	/** 최종변경번호 */
	private static final int LEN_LAST_SCN_NO = 20;
	/** 지연초 */
	private static final int LEN_DELAY_SEC = 7;
	/** 전체적재여부 */
	private static final int LEN_FULL_LOAD_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(StChangeLogVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getChangeLogNo(), LEN_CHANGE_LOG_NO);
		rec.putText(vo.getSrcTableNm(), LEN_SRC_TABLE_NM);
		rec.putText(vo.getCaptureDt(), LEN_CAPTURE_DT);
		rec.putNumber(vo.getInsertCnt(), LEN_INSERT_CNT);
		rec.putNumber(vo.getUpdateCnt(), LEN_UPDATE_CNT);
		rec.putNumber(vo.getDeleteCnt(), LEN_DELETE_CNT);
		rec.putText(vo.getLastScnNo(), LEN_LAST_SCN_NO);
		rec.putNumber(vo.getDelaySec(), LEN_DELAY_SEC);
		rec.putText(vo.getFullLoadYn(), LEN_FULL_LOAD_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public StChangeLogVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		StChangeLogVO vo = new StChangeLogVO();
		vo.setChangeLogNo(rec.getText(LEN_CHANGE_LOG_NO));
		vo.setSrcTableNm(rec.getText(LEN_SRC_TABLE_NM));
		vo.setCaptureDt(rec.getText(LEN_CAPTURE_DT));
		vo.setInsertCnt(rec.getNumber(LEN_INSERT_CNT));
		vo.setUpdateCnt(rec.getNumber(LEN_UPDATE_CNT));
		vo.setDeleteCnt(rec.getNumber(LEN_DELETE_CNT));
		vo.setLastScnNo(rec.getText(LEN_LAST_SCN_NO));
		vo.setDelaySec(rec.getNumber(LEN_DELAY_SEC));
		vo.setFullLoadYn(rec.getText(LEN_FULL_LOAD_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<StChangeLogVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (StChangeLogVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<StChangeLogVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<StChangeLogVO> list = new ArrayList<StChangeLogVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				StChangeLogVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(StChangeLogVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<StChangeLogVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
