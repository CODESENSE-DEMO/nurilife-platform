package kr.co.nurilife.fis.gl.service;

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
 * @Class Name : GlSlipIfRecord.java
 * @Description : 회계전표 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     임재현         최초생성
 * @ 2013.02.11     박지영         CSR-2013-0457 불필요 로그 정리
 * @ 2023.12.09     정수진         CSR-2023-0453 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class GlSlipIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FISG001";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 507;

	private static final int LEN_GUBUN = 1;
	/** 전표번호 */
	private static final int LEN_SLIP_NO = 14;
	/** 전표일자 */
	private static final int LEN_SLIP_DT = 8;
	/** 전표유형 */
	private static final int LEN_SLIP_TYPE_CD = 2;
	/** 회계단위 */
	private static final int LEN_ACCT_UNIT_CD = 6;
	/** 발의부서 */
	private static final int LEN_DEPT_CD = 10;
	/** 전표제목 */
	private static final int LEN_SLIP_NM = 200;
	/** 차변금액 */
	private static final int LEN_DEBIT_AMT = 15;
	/** 대변금액 */
	private static final int LEN_CREDIT_AMT = 15;
	/** 통화코드 */
	private static final int LEN_CURR_CD = 3;
	/** 환율 */
	private static final int LEN_EXCH_RATE = 10;
	/** 역분개여부 */
	private static final int LEN_REV_SLIP_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(GlSlipVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getSlipNo(), LEN_SLIP_NO);
		rec.putText(vo.getSlipDt(), LEN_SLIP_DT);
		rec.putText(vo.getSlipTypeCd(), LEN_SLIP_TYPE_CD);
		rec.putText(vo.getAcctUnitCd(), LEN_ACCT_UNIT_CD);
		rec.putText(vo.getDeptCd(), LEN_DEPT_CD);
		rec.putText(vo.getSlipNm(), LEN_SLIP_NM);
		rec.putNumber(vo.getDebitAmt(), LEN_DEBIT_AMT);
		rec.putNumber(vo.getCreditAmt(), LEN_CREDIT_AMT);
		rec.putText(vo.getCurrCd(), LEN_CURR_CD);
		rec.putNumber(vo.getExchRate(), LEN_EXCH_RATE);
		rec.putText(vo.getRevSlipYn(), LEN_REV_SLIP_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public GlSlipVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		GlSlipVO vo = new GlSlipVO();
		vo.setSlipNo(rec.getText(LEN_SLIP_NO));
		vo.setSlipDt(rec.getText(LEN_SLIP_DT));
		vo.setSlipTypeCd(rec.getText(LEN_SLIP_TYPE_CD));
		vo.setAcctUnitCd(rec.getText(LEN_ACCT_UNIT_CD));
		vo.setDeptCd(rec.getText(LEN_DEPT_CD));
		vo.setSlipNm(rec.getText(LEN_SLIP_NM));
		vo.setDebitAmt(rec.getNumber(LEN_DEBIT_AMT));
		vo.setCreditAmt(rec.getNumber(LEN_CREDIT_AMT));
		vo.setCurrCd(rec.getText(LEN_CURR_CD));
		vo.setExchRate(rec.getNumber(LEN_EXCH_RATE));
		vo.setRevSlipYn(rec.getText(LEN_REV_SLIP_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<GlSlipVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (GlSlipVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<GlSlipVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<GlSlipVO> list = new ArrayList<GlSlipVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				GlSlipVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(GlSlipVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getDebitAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<GlSlipVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
