package kr.co.nurilife.cpt.py.service;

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
 * @Class Name : PyOnlinePayIfRecord.java
 * @Description : 온라인납입 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.06     임재현         최초생성
 * @ 2023.11.21     황보람         CSR-2023-0584 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PyOnlinePayIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CPTP012";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 398;

	private static final int LEN_GUBUN = 1;
	/** 납입번호 */
	private static final int LEN_ONLINE_PAY_NO = 20;
	/** 계약번호 */
	private static final int LEN_CONT_NO = 14;
	/** 회원명 */
	private static final int LEN_MEMBER_NM = 50;
	/** 납입일자 */
	private static final int LEN_PAY_DT = 8;
	/** 납입수단 */
	private static final int LEN_PAY_METHOD_CD = 2;
	/** 납입회차 */
	private static final int LEN_PAY_TIMES = 4;
	/** 보험료금액 */
	private static final int LEN_PREM_AMT = 13;
	/** 할인금액 */
	private static final int LEN_DISC_AMT = 10;
	/** 결제금액 */
	private static final int LEN_PAY_AMT = 13;
	/** PG거래번호 */
	private static final int LEN_PG_TRAN_NO = 40;
	/** 취소여부 */
	private static final int LEN_CANCEL_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(PyOnlinePayVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getOnlinePayNo(), LEN_ONLINE_PAY_NO);
		rec.putText(vo.getContNo(), LEN_CONT_NO);
		rec.putText(vo.getMemberNm(), LEN_MEMBER_NM);
		rec.putText(vo.getPayDt(), LEN_PAY_DT);
		rec.putText(vo.getPayMethodCd(), LEN_PAY_METHOD_CD);
		rec.putNumber(vo.getPayTimes(), LEN_PAY_TIMES);
		rec.putNumber(vo.getPremAmt(), LEN_PREM_AMT);
		rec.putNumber(vo.getDiscAmt(), LEN_DISC_AMT);
		rec.putNumber(vo.getPayAmt(), LEN_PAY_AMT);
		rec.putText(vo.getPgTranNo(), LEN_PG_TRAN_NO);
		rec.putText(vo.getCancelYn(), LEN_CANCEL_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public PyOnlinePayVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		PyOnlinePayVO vo = new PyOnlinePayVO();
		vo.setOnlinePayNo(rec.getText(LEN_ONLINE_PAY_NO));
		vo.setContNo(rec.getText(LEN_CONT_NO));
		vo.setMemberNm(rec.getText(LEN_MEMBER_NM));
		vo.setPayDt(rec.getText(LEN_PAY_DT));
		vo.setPayMethodCd(rec.getText(LEN_PAY_METHOD_CD));
		vo.setPayTimes(rec.getNumber(LEN_PAY_TIMES));
		vo.setPremAmt(rec.getNumber(LEN_PREM_AMT));
		vo.setDiscAmt(rec.getNumber(LEN_DISC_AMT));
		vo.setPayAmt(rec.getNumber(LEN_PAY_AMT));
		vo.setPgTranNo(rec.getText(LEN_PG_TRAN_NO));
		vo.setCancelYn(rec.getText(LEN_CANCEL_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<PyOnlinePayVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (PyOnlinePayVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<PyOnlinePayVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<PyOnlinePayVO> list = new ArrayList<PyOnlinePayVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				PyOnlinePayVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(PyOnlinePayVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getPremAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<PyOnlinePayVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
