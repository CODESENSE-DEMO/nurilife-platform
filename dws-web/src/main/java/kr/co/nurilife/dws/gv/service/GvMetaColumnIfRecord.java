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
 * @Class Name : GvMetaColumnIfRecord.java
 * @Description : 컬럼메타 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     박지영         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class GvMetaColumnIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "DWSG019";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 535;

	private static final int LEN_GUBUN = 1;
	/** 메타번호 */
	private static final int LEN_META_NO = 14;
	/** 테이블명 */
	private static final int LEN_TABLE_NM = 60;
	/** 컬럼명 */
	private static final int LEN_COLUMN_NM = 60;
	/** 컬럼한글명 */
	private static final int LEN_COLUMN_KOR_NM = 100;
	/** 데이터유형 */
	private static final int LEN_DATA_TYPE_CD = 2;
	/** 데이터길이 */
	private static final int LEN_DATA_LEN = 6;
	/** 등록일자 */
	private static final int LEN_REGIST_DT = 8;
	/** 개인정보여부 */
	private static final int LEN_PERSONAL_YN = 1;
	/** 암호화여부 */
	private static final int LEN_ENCRYPT_YN = 1;
	/** 도메인명 */
	private static final int LEN_DOMAIN_NM = 60;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(GvMetaColumnVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getMetaNo(), LEN_META_NO);
		rec.putText(vo.getTableNm(), LEN_TABLE_NM);
		rec.putText(vo.getColumnNm(), LEN_COLUMN_NM);
		rec.putText(vo.getColumnKorNm(), LEN_COLUMN_KOR_NM);
		rec.putText(vo.getDataTypeCd(), LEN_DATA_TYPE_CD);
		rec.putNumber(vo.getDataLen(), LEN_DATA_LEN);
		rec.putText(vo.getRegistDt(), LEN_REGIST_DT);
		rec.putText(vo.getPersonalYn(), LEN_PERSONAL_YN);
		rec.putText(vo.getEncryptYn(), LEN_ENCRYPT_YN);
		rec.putText(vo.getDomainNm(), LEN_DOMAIN_NM);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public GvMetaColumnVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		GvMetaColumnVO vo = new GvMetaColumnVO();
		vo.setMetaNo(rec.getText(LEN_META_NO));
		vo.setTableNm(rec.getText(LEN_TABLE_NM));
		vo.setColumnNm(rec.getText(LEN_COLUMN_NM));
		vo.setColumnKorNm(rec.getText(LEN_COLUMN_KOR_NM));
		vo.setDataTypeCd(rec.getText(LEN_DATA_TYPE_CD));
		vo.setDataLen(rec.getNumber(LEN_DATA_LEN));
		vo.setRegistDt(rec.getText(LEN_REGIST_DT));
		vo.setPersonalYn(rec.getText(LEN_PERSONAL_YN));
		vo.setEncryptYn(rec.getText(LEN_ENCRYPT_YN));
		vo.setDomainNm(rec.getText(LEN_DOMAIN_NM));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<GvMetaColumnVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (GvMetaColumnVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<GvMetaColumnVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<GvMetaColumnVO> list = new ArrayList<GvMetaColumnVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				GvMetaColumnVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(GvMetaColumnVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<GvMetaColumnVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
