package kr.co.nurilife.sfa.rm.service;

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
 * @Class Name : RmDismissIfRecord.java
 * @Description : 해촉 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     최동욱         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RmDismissIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAR019";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 353;

	private static final int LEN_GUBUN = 1;
	/** 해촉번호 */
	private static final int LEN_DISMISS_NO = 14;
	/** 설계사코드 */
	private static final int LEN_AGENT_CD = 8;
	/** 설계사명 */
	private static final int LEN_AGENT_NM = 50;
	/** 신청일자 */
	private static final int LEN_REQUEST_DT = 8;
	/** 해촉일자 */
	private static final int LEN_DISMISS_DT = 8;
	/** 해촉사유 */
	private static final int LEN_REASON_CD = 2;
	/** 잔여계약건수 */
	private static final int LEN_REMAIN_CONT_CNT = 7;
	/** 이관설계사 */
	private static final int LEN_TRANSFER_AGENT_CD = 8;
	/** 미지급수수료금액 */
	private static final int LEN_UNPAID_COMM_AMT = 12;
	/** 반환금액 */
	private static final int LEN_RETURN_AMT = 12;
	/** 재위촉제한여부 */
	private static final int LEN_BLACK_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(RmDismissVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getDismissNo(), LEN_DISMISS_NO);
		rec.putText(vo.getAgentCd(), LEN_AGENT_CD);
		rec.putText(vo.getAgentNm(), LEN_AGENT_NM);
		rec.putText(vo.getRequestDt(), LEN_REQUEST_DT);
		rec.putText(vo.getDismissDt(), LEN_DISMISS_DT);
		rec.putText(vo.getReasonCd(), LEN_REASON_CD);
		rec.putNumber(vo.getRemainContCnt(), LEN_REMAIN_CONT_CNT);
		rec.putText(vo.getTransferAgentCd(), LEN_TRANSFER_AGENT_CD);
		rec.putNumber(vo.getUnpaidCommAmt(), LEN_UNPAID_COMM_AMT);
		rec.putNumber(vo.getReturnAmt(), LEN_RETURN_AMT);
		rec.putText(vo.getBlackYn(), LEN_BLACK_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public RmDismissVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		RmDismissVO vo = new RmDismissVO();
		vo.setDismissNo(rec.getText(LEN_DISMISS_NO));
		vo.setAgentCd(rec.getText(LEN_AGENT_CD));
		vo.setAgentNm(rec.getText(LEN_AGENT_NM));
		vo.setRequestDt(rec.getText(LEN_REQUEST_DT));
		vo.setDismissDt(rec.getText(LEN_DISMISS_DT));
		vo.setReasonCd(rec.getText(LEN_REASON_CD));
		vo.setRemainContCnt(rec.getNumber(LEN_REMAIN_CONT_CNT));
		vo.setTransferAgentCd(rec.getText(LEN_TRANSFER_AGENT_CD));
		vo.setUnpaidCommAmt(rec.getNumber(LEN_UNPAID_COMM_AMT));
		vo.setReturnAmt(rec.getNumber(LEN_RETURN_AMT));
		vo.setBlackYn(rec.getText(LEN_BLACK_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<RmDismissVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (RmDismissVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<RmDismissVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<RmDismissVO> list = new ArrayList<RmDismissVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				RmDismissVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(RmDismissVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getUnpaidCommAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<RmDismissVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
