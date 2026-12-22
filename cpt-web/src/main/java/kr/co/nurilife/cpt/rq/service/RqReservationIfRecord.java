package kr.co.nurilife.cpt.rq.service;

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
 * @Class Name : RqReservationIfRecord.java
 * @Description : 상담예약 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.16     오지은         최초생성
 * @ 2022.02.08     강민호         CSR-2022-0724 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RqReservationIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CPTR011";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 345;

	private static final int LEN_GUBUN = 1;
	/** 예약번호 */
	private static final int LEN_RESERVE_NO = 14;
	/** 회원번호 */
	private static final int LEN_MEMBER_NO = 14;
	/** 회원명 */
	private static final int LEN_MEMBER_NM = 50;
	/** 지점코드 */
	private static final int LEN_BRANCH_CD = 6;
	/** 예약일자 */
	private static final int LEN_RESERVE_DT = 8;
	/** 예약시각 */
	private static final int LEN_RESERVE_TM = 4;
	/** 상담유형 */
	private static final int LEN_CONSULT_TYPE_CD = 2;
	/** 연락처 */
	private static final int LEN_TEL_NO = 20;
	/** 방문여부 */
	private static final int LEN_VISIT_YN = 1;
	/** 미방문횟수 */
	private static final int LEN_NO_SHOW_CNT = 3;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(RqReservationVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getReserveNo(), LEN_RESERVE_NO);
		rec.putText(vo.getMemberNo(), LEN_MEMBER_NO);
		rec.putText(vo.getMemberNm(), LEN_MEMBER_NM);
		rec.putText(vo.getBranchCd(), LEN_BRANCH_CD);
		rec.putText(vo.getReserveDt(), LEN_RESERVE_DT);
		rec.putText(vo.getReserveTm(), LEN_RESERVE_TM);
		rec.putText(vo.getConsultTypeCd(), LEN_CONSULT_TYPE_CD);
		rec.putText(vo.getTelNo(), LEN_TEL_NO);
		rec.putText(vo.getVisitYn(), LEN_VISIT_YN);
		rec.putNumber(vo.getNoShowCnt(), LEN_NO_SHOW_CNT);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public RqReservationVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		RqReservationVO vo = new RqReservationVO();
		vo.setReserveNo(rec.getText(LEN_RESERVE_NO));
		vo.setMemberNo(rec.getText(LEN_MEMBER_NO));
		vo.setMemberNm(rec.getText(LEN_MEMBER_NM));
		vo.setBranchCd(rec.getText(LEN_BRANCH_CD));
		vo.setReserveDt(rec.getText(LEN_RESERVE_DT));
		vo.setReserveTm(rec.getText(LEN_RESERVE_TM));
		vo.setConsultTypeCd(rec.getText(LEN_CONSULT_TYPE_CD));
		vo.setTelNo(rec.getText(LEN_TEL_NO));
		vo.setVisitYn(rec.getText(LEN_VISIT_YN));
		vo.setNoShowCnt(rec.getNumber(LEN_NO_SHOW_CNT));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<RqReservationVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (RqReservationVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<RqReservationVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<RqReservationVO> list = new ArrayList<RqReservationVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				RqReservationVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(RqReservationVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<RqReservationVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
