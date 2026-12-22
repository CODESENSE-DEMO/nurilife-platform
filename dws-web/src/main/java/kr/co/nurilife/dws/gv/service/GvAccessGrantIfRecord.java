package kr.co.nurilife.dws.gv.service;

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
 * @Class Name : GvAccessGrantIfRecord.java
 * @Description : 데이터권한 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.04     임재현         최초생성
 * @ 2021.09.09     최동욱         CSR-2021-0081 화면 항목 변경
 * @ 2022.08.03     강민호         CSR-2022-0118 차세대 전환 대응
 * @ 2022.08.14     오지은         CSR-2022-0484 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class GvAccessGrantIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "DWSG020";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 603;

	private static final int LEN_GUBUN = 1;
	/** 권한번호 */
	private static final int LEN_GRANT_NO = 14;
	/** 사용자ID */
	private static final int LEN_USER_ID = 20;
	/** 사용자명 */
	private static final int LEN_USER_NM = 50;
	/** 테이블명 */
	private static final int LEN_TABLE_NM = 60;
	/** 권한유형 */
	private static final int LEN_GRANT_TYPE_CD = 2;
	/** 신청일자 */
	private static final int LEN_REQ_DT = 8;
	/** 권한시작일자 */
	private static final int LEN_GRANT_START_DT = 8;
	/** 권한종료일자 */
	private static final int LEN_GRANT_END_DT = 8;
	/** 사용목적 */
	private static final int LEN_PURPOSE_CN = 200;
	/** 조회제한건수 */
	private static final int LEN_ROW_LIMIT_CNT = 9;
	/** 마스킹여부 */
	private static final int LEN_MASK_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(GvAccessGrantVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getGrantNo(), LEN_GRANT_NO);
		rec.putText(vo.getUserId(), LEN_USER_ID);
		rec.putText(vo.getUserNm(), LEN_USER_NM);
		rec.putText(vo.getTableNm(), LEN_TABLE_NM);
		rec.putText(vo.getGrantTypeCd(), LEN_GRANT_TYPE_CD);
		rec.putText(vo.getReqDt(), LEN_REQ_DT);
		rec.putText(vo.getGrantStartDt(), LEN_GRANT_START_DT);
		rec.putText(vo.getGrantEndDt(), LEN_GRANT_END_DT);
		rec.putText(vo.getPurposeCn(), LEN_PURPOSE_CN);
		rec.putNumber(vo.getRowLimitCnt(), LEN_ROW_LIMIT_CNT);
		rec.putText(vo.getMaskYn(), LEN_MASK_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public GvAccessGrantVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		GvAccessGrantVO vo = new GvAccessGrantVO();
		vo.setGrantNo(rec.getText(LEN_GRANT_NO));
		vo.setUserId(rec.getText(LEN_USER_ID));
		vo.setUserNm(rec.getText(LEN_USER_NM));
		vo.setTableNm(rec.getText(LEN_TABLE_NM));
		vo.setGrantTypeCd(rec.getText(LEN_GRANT_TYPE_CD));
		vo.setReqDt(rec.getText(LEN_REQ_DT));
		vo.setGrantStartDt(rec.getText(LEN_GRANT_START_DT));
		vo.setGrantEndDt(rec.getText(LEN_GRANT_END_DT));
		vo.setPurposeCn(rec.getText(LEN_PURPOSE_CN));
		vo.setRowLimitCnt(rec.getNumber(LEN_ROW_LIMIT_CNT));
		vo.setMaskYn(rec.getText(LEN_MASK_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<GvAccessGrantVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (GvAccessGrantVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<GvAccessGrantVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<GvAccessGrantVO> list = new ArrayList<GvAccessGrantVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				GvAccessGrantVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(GvAccessGrantVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<GvAccessGrantVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
