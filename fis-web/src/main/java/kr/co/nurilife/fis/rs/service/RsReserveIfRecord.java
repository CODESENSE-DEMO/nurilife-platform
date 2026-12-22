package kr.co.nurilife.fis.rs.service;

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
 * @Class Name : RsReserveIfRecord.java
 * @Description : 책임준비금 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.21     권혁진         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RsReserveIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FISR015";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 314;

	private static final int LEN_GUBUN = 1;
	/** 산출번호 */
	private static final int LEN_RESERVE_NO = 14;
	/** 기준일자 */
	private static final int LEN_BASE_DT = 8;
	/** 상품분류 */
	private static final int LEN_PROD_CAT_CD = 2;
	/** 준비금유형 */
	private static final int LEN_RESERVE_TYPE_CD = 2;
	/** 계약건수 */
	private static final int LEN_CONT_CNT = 9;
	/** 순보험료금액 */
	private static final int LEN_NET_PREM_AMT = 15;
	/** 적립금액 */
	private static final int LEN_RESERVE_AMT = 15;
	/** 전기적립금액 */
	private static final int LEN_BEF_RESERVE_AMT = 15;
	/** 적용이율 */
	private static final int LEN_INT_RATE = 10;
	/** 검증여부 */
	private static final int LEN_VERIFY_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(RsReserveVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getReserveNo(), LEN_RESERVE_NO);
		rec.putText(vo.getBaseDt(), LEN_BASE_DT);
		rec.putText(vo.getProdCatCd(), LEN_PROD_CAT_CD);
		rec.putText(vo.getReserveTypeCd(), LEN_RESERVE_TYPE_CD);
		rec.putNumber(vo.getContCnt(), LEN_CONT_CNT);
		rec.putNumber(vo.getNetPremAmt(), LEN_NET_PREM_AMT);
		rec.putNumber(vo.getReserveAmt(), LEN_RESERVE_AMT);
		rec.putNumber(vo.getBefReserveAmt(), LEN_BEF_RESERVE_AMT);
		rec.putNumber(vo.getIntRate(), LEN_INT_RATE);
		rec.putText(vo.getVerifyYn(), LEN_VERIFY_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public RsReserveVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		RsReserveVO vo = new RsReserveVO();
		vo.setReserveNo(rec.getText(LEN_RESERVE_NO));
		vo.setBaseDt(rec.getText(LEN_BASE_DT));
		vo.setProdCatCd(rec.getText(LEN_PROD_CAT_CD));
		vo.setReserveTypeCd(rec.getText(LEN_RESERVE_TYPE_CD));
		vo.setContCnt(rec.getNumber(LEN_CONT_CNT));
		vo.setNetPremAmt(rec.getNumber(LEN_NET_PREM_AMT));
		vo.setReserveAmt(rec.getNumber(LEN_RESERVE_AMT));
		vo.setBefReserveAmt(rec.getNumber(LEN_BEF_RESERVE_AMT));
		vo.setIntRate(rec.getNumber(LEN_INT_RATE));
		vo.setVerifyYn(rec.getText(LEN_VERIFY_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<RsReserveVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (RsReserveVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<RsReserveVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<RsReserveVO> list = new ArrayList<RsReserveVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				RsReserveVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(RsReserveVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getNetPremAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<RsReserveVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
