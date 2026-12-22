package kr.co.nurilife.fis.iv.service;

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
 * @Class Name : IvBondIfRecord.java
 * @Description : 채권투자 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     권혁진         최초생성
 * @ 2014.02.01     신미경         CSR-2014-0687 불필요 로그 정리
 * @ 2018.01.12     김성훈         CSR-2018-0502 정렬순서 변경
 * @ 2021.12.26     정수진         CSR-2021-0826 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class IvBondIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FISI012";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 507;

	private static final int LEN_GUBUN = 1;
	/** 종목번호 */
	private static final int LEN_BOND_NO = 14;
	/** 종목명 */
	private static final int LEN_BOND_NM = 100;
	/** 발행기관명 */
	private static final int LEN_ISSUER_NM = 100;
	/** 발행일자 */
	private static final int LEN_ISSUE_DT = 8;
	/** 만기일자 */
	private static final int LEN_MATURITY_DT = 8;
	/** 액면금액 */
	private static final int LEN_FACE_AMT = 15;
	/** 매입금액 */
	private static final int LEN_BUY_AMT = 15;
	/** 표면이율 */
	private static final int LEN_COUPON_RATE = 10;
	/** 수익률 */
	private static final int LEN_YIELD_RATE = 10;
	/** 신용등급 */
	private static final int LEN_CREDIT_GRADE_CD = 2;
	/** 이자주기개월 */
	private static final int LEN_INT_CYCLE_MM = 2;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(IvBondVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getBondNo(), LEN_BOND_NO);
		rec.putText(vo.getBondNm(), LEN_BOND_NM);
		rec.putText(vo.getIssuerNm(), LEN_ISSUER_NM);
		rec.putText(vo.getIssueDt(), LEN_ISSUE_DT);
		rec.putText(vo.getMaturityDt(), LEN_MATURITY_DT);
		rec.putNumber(vo.getFaceAmt(), LEN_FACE_AMT);
		rec.putNumber(vo.getBuyAmt(), LEN_BUY_AMT);
		rec.putNumber(vo.getCouponRate(), LEN_COUPON_RATE);
		rec.putNumber(vo.getYieldRate(), LEN_YIELD_RATE);
		rec.putText(vo.getCreditGradeCd(), LEN_CREDIT_GRADE_CD);
		rec.putNumber(vo.getIntCycleMm(), LEN_INT_CYCLE_MM);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public IvBondVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		IvBondVO vo = new IvBondVO();
		vo.setBondNo(rec.getText(LEN_BOND_NO));
		vo.setBondNm(rec.getText(LEN_BOND_NM));
		vo.setIssuerNm(rec.getText(LEN_ISSUER_NM));
		vo.setIssueDt(rec.getText(LEN_ISSUE_DT));
		vo.setMaturityDt(rec.getText(LEN_MATURITY_DT));
		vo.setFaceAmt(rec.getNumber(LEN_FACE_AMT));
		vo.setBuyAmt(rec.getNumber(LEN_BUY_AMT));
		vo.setCouponRate(rec.getNumber(LEN_COUPON_RATE));
		vo.setYieldRate(rec.getNumber(LEN_YIELD_RATE));
		vo.setCreditGradeCd(rec.getText(LEN_CREDIT_GRADE_CD));
		vo.setIntCycleMm(rec.getNumber(LEN_INT_CYCLE_MM));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<IvBondVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (IvBondVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<IvBondVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<IvBondVO> list = new ArrayList<IvBondVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				IvBondVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(IvBondVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getFaceAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<IvBondVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
