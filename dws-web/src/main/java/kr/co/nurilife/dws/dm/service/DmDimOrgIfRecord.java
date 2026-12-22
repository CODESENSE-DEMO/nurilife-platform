package kr.co.nurilife.dws.dm.service;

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
 * @Class Name : DmDimOrgIfRecord.java
 * @Description : 조직차원 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     오지은         최초생성
 * @ 2019.06.21     정수진         CSR-2019-0684 성능 개선(인덱스 힌트 추가)
 * @ 2021.01.14     최동욱         CSR-2021-0856 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class DmDimOrgIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "DWSD006";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 376;

	private static final int LEN_GUBUN = 1;
	/** 조직키 */
	private static final int LEN_ORG_KEY = 14;
	/** 조직코드 */
	private static final int LEN_ORG_CD = 6;
	/** 조직명 */
	private static final int LEN_ORG_NM = 100;
	/** 상위조직 */
	private static final int LEN_UPPER_ORG_CD = 6;
	/** 조직레벨 */
	private static final int LEN_ORG_LEVEL = 2;
	/** 조직유형 */
	private static final int LEN_ORG_TYPE_CD = 2;
	/** 유효시작일자 */
	private static final int LEN_VALID_START_DT = 8;
	/** 유효종료일자 */
	private static final int LEN_VALID_END_DT = 8;
	/** 인원수 */
	private static final int LEN_HEAD_CNT = 6;
	/** 폐쇄여부 */
	private static final int LEN_CLOSE_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(DmDimOrgVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getOrgKey(), LEN_ORG_KEY);
		rec.putText(vo.getOrgCd(), LEN_ORG_CD);
		rec.putText(vo.getOrgNm(), LEN_ORG_NM);
		rec.putText(vo.getUpperOrgCd(), LEN_UPPER_ORG_CD);
		rec.putNumber(vo.getOrgLevel(), LEN_ORG_LEVEL);
		rec.putText(vo.getOrgTypeCd(), LEN_ORG_TYPE_CD);
		rec.putText(vo.getValidStartDt(), LEN_VALID_START_DT);
		rec.putText(vo.getValidEndDt(), LEN_VALID_END_DT);
		rec.putNumber(vo.getHeadCnt(), LEN_HEAD_CNT);
		rec.putText(vo.getCloseYn(), LEN_CLOSE_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public DmDimOrgVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		DmDimOrgVO vo = new DmDimOrgVO();
		vo.setOrgKey(rec.getText(LEN_ORG_KEY));
		vo.setOrgCd(rec.getText(LEN_ORG_CD));
		vo.setOrgNm(rec.getText(LEN_ORG_NM));
		vo.setUpperOrgCd(rec.getText(LEN_UPPER_ORG_CD));
		vo.setOrgLevel(rec.getNumber(LEN_ORG_LEVEL));
		vo.setOrgTypeCd(rec.getText(LEN_ORG_TYPE_CD));
		vo.setValidStartDt(rec.getText(LEN_VALID_START_DT));
		vo.setValidEndDt(rec.getText(LEN_VALID_END_DT));
		vo.setHeadCnt(rec.getNumber(LEN_HEAD_CNT));
		vo.setCloseYn(rec.getText(LEN_CLOSE_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<DmDimOrgVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (DmDimOrgVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<DmDimOrgVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<DmDimOrgVO> list = new ArrayList<DmDimOrgVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				DmDimOrgVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(DmDimOrgVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<DmDimOrgVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
