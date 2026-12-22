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
 * @Class Name : StEtlJobIfRecord.java
 * @Description : 적재작업 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.04     최동욱         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class StEtlJobIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "DWSS001";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 505;

	private static final int LEN_GUBUN = 1;
	/** 작업번호 */
	private static final int LEN_ETL_JOB_NO = 14;
	/** 작업명 */
	private static final int LEN_ETL_JOB_NM = 100;
	/** 원천시스템 */
	private static final int LEN_SRC_SYS_CD = 6;
	/** 원천테이블명 */
	private static final int LEN_SRC_TABLE_NM = 60;
	/** 대상테이블명 */
	private static final int LEN_TGT_TABLE_NM = 60;
	/** 실행주기 */
	private static final int LEN_CYCLE_CD = 2;
	/** 기준일자 */
	private static final int LEN_BASE_DT = 8;
	/** 추출건수 */
	private static final int LEN_READ_CNT = 12;
	/** 적재건수 */
	private static final int LEN_WRITE_CNT = 12;
	/** 소요초 */
	private static final int LEN_ELAPSED_SEC = 7;
	/** 병렬여부 */
	private static final int LEN_PARALLEL_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(StEtlJobVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getEtlJobNo(), LEN_ETL_JOB_NO);
		rec.putText(vo.getEtlJobNm(), LEN_ETL_JOB_NM);
		rec.putText(vo.getSrcSysCd(), LEN_SRC_SYS_CD);
		rec.putText(vo.getSrcTableNm(), LEN_SRC_TABLE_NM);
		rec.putText(vo.getTgtTableNm(), LEN_TGT_TABLE_NM);
		rec.putText(vo.getCycleCd(), LEN_CYCLE_CD);
		rec.putText(vo.getBaseDt(), LEN_BASE_DT);
		rec.putNumber(vo.getReadCnt(), LEN_READ_CNT);
		rec.putNumber(vo.getWriteCnt(), LEN_WRITE_CNT);
		rec.putNumber(vo.getElapsedSec(), LEN_ELAPSED_SEC);
		rec.putText(vo.getParallelYn(), LEN_PARALLEL_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public StEtlJobVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		StEtlJobVO vo = new StEtlJobVO();
		vo.setEtlJobNo(rec.getText(LEN_ETL_JOB_NO));
		vo.setEtlJobNm(rec.getText(LEN_ETL_JOB_NM));
		vo.setSrcSysCd(rec.getText(LEN_SRC_SYS_CD));
		vo.setSrcTableNm(rec.getText(LEN_SRC_TABLE_NM));
		vo.setTgtTableNm(rec.getText(LEN_TGT_TABLE_NM));
		vo.setCycleCd(rec.getText(LEN_CYCLE_CD));
		vo.setBaseDt(rec.getText(LEN_BASE_DT));
		vo.setReadCnt(rec.getNumber(LEN_READ_CNT));
		vo.setWriteCnt(rec.getNumber(LEN_WRITE_CNT));
		vo.setElapsedSec(rec.getNumber(LEN_ELAPSED_SEC));
		vo.setParallelYn(rec.getText(LEN_PARALLEL_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<StEtlJobVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (StEtlJobVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<StEtlJobVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<StEtlJobVO> list = new ArrayList<StEtlJobVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				StEtlJobVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(StEtlJobVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<StEtlJobVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
