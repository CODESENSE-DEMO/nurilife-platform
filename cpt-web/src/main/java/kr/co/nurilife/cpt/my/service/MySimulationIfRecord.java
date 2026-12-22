package kr.co.nurilife.cpt.my.service;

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
 * @Class Name : MySimulationIfRecord.java
 * @Description : 해약환급금조회 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     강민호         최초생성
 * @ 2022.08.16     서준호         CSR-2022-0006 성능 개선(인덱스 힌트 추가)
 * @ 2024.04.25     신미경         CSR-2024-0723 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class MySimulationIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CPTM006";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 395;

	private static final int LEN_GUBUN = 1;
	/** 조회번호 */
	private static final int LEN_SIMUL_NO = 14;
	/** 계약번호 */
	private static final int LEN_CONT_NO = 14;
	/** 회원명 */
	private static final int LEN_MEMBER_NM = 50;
	/** 기준일자 */
	private static final int LEN_BASE_DT = 8;
	/** 기납입보험료금액 */
	private static final int LEN_PAID_PREM_AMT = 15;
	/** 적립금액 */
	private static final int LEN_RESERVE_AMT = 15;
	/** 해약환급금액 */
	private static final int LEN_SURRENDER_AMT = 15;
	/** 대출원리금액 */
	private static final int LEN_LOAN_AMT = 15;
	/** 실수령금액 */
	private static final int LEN_NET_AMT = 16;
	/** 환급률 */
	private static final int LEN_RETURN_RATE = 10;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(MySimulationVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getSimulNo(), LEN_SIMUL_NO);
		rec.putText(vo.getContNo(), LEN_CONT_NO);
		rec.putText(vo.getMemberNm(), LEN_MEMBER_NM);
		rec.putText(vo.getBaseDt(), LEN_BASE_DT);
		rec.putNumber(vo.getPaidPremAmt(), LEN_PAID_PREM_AMT);
		rec.putNumber(vo.getReserveAmt(), LEN_RESERVE_AMT);
		rec.putNumber(vo.getSurrenderAmt(), LEN_SURRENDER_AMT);
		rec.putNumber(vo.getLoanAmt(), LEN_LOAN_AMT);
		rec.putNumber(vo.getNetAmt(), LEN_NET_AMT);
		rec.putNumber(vo.getReturnRate(), LEN_RETURN_RATE);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public MySimulationVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		MySimulationVO vo = new MySimulationVO();
		vo.setSimulNo(rec.getText(LEN_SIMUL_NO));
		vo.setContNo(rec.getText(LEN_CONT_NO));
		vo.setMemberNm(rec.getText(LEN_MEMBER_NM));
		vo.setBaseDt(rec.getText(LEN_BASE_DT));
		vo.setPaidPremAmt(rec.getNumber(LEN_PAID_PREM_AMT));
		vo.setReserveAmt(rec.getNumber(LEN_RESERVE_AMT));
		vo.setSurrenderAmt(rec.getNumber(LEN_SURRENDER_AMT));
		vo.setLoanAmt(rec.getNumber(LEN_LOAN_AMT));
		vo.setNetAmt(rec.getNumber(LEN_NET_AMT));
		vo.setReturnRate(rec.getNumber(LEN_RETURN_RATE));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<MySimulationVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (MySimulationVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<MySimulationVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<MySimulationVO> list = new ArrayList<MySimulationVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				MySimulationVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(MySimulationVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getPaidPremAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<MySimulationVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
