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
 * @Class Name : RmContTransferIfRecord.java
 * @Description : 계약이관 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     임재현         최초생성
 * @ 2016.08.19     권혁진         CSR-2016-0155 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RmContTransferIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAR020";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 392;

	private static final int LEN_GUBUN = 1;
	/** 이관번호 */
	private static final int LEN_CONT_TRANSFER_NO = 14;
	/** 이전설계사 */
	private static final int LEN_FROM_AGENT_CD = 8;
	/** 인수설계사 */
	private static final int LEN_TO_AGENT_CD = 8;
	/** 이관일자 */
	private static final int LEN_TRANSFER_DT = 8;
	/** 이관사유 */
	private static final int LEN_REASON_CD = 2;
	/** 이관계약건수 */
	private static final int LEN_CONT_CNT = 7;
	/** 이관보험료금액 */
	private static final int LEN_PREM_AMT = 13;
	/** 고객동의여부 */
	private static final int LEN_CUST_AGREE_YN = 1;
	/** 안내일자 */
	private static final int LEN_NOTICE_DT = 8;
	/** 이관명 */
	private static final int LEN_TRANSFER_NM = 100;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(RmContTransferVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getContTransferNo(), LEN_CONT_TRANSFER_NO);
		rec.putText(vo.getFromAgentCd(), LEN_FROM_AGENT_CD);
		rec.putText(vo.getToAgentCd(), LEN_TO_AGENT_CD);
		rec.putText(vo.getTransferDt(), LEN_TRANSFER_DT);
		rec.putText(vo.getReasonCd(), LEN_REASON_CD);
		rec.putNumber(vo.getContCnt(), LEN_CONT_CNT);
		rec.putNumber(vo.getPremAmt(), LEN_PREM_AMT);
		rec.putText(vo.getCustAgreeYn(), LEN_CUST_AGREE_YN);
		rec.putText(vo.getNoticeDt(), LEN_NOTICE_DT);
		rec.putText(vo.getTransferNm(), LEN_TRANSFER_NM);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public RmContTransferVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		RmContTransferVO vo = new RmContTransferVO();
		vo.setContTransferNo(rec.getText(LEN_CONT_TRANSFER_NO));
		vo.setFromAgentCd(rec.getText(LEN_FROM_AGENT_CD));
		vo.setToAgentCd(rec.getText(LEN_TO_AGENT_CD));
		vo.setTransferDt(rec.getText(LEN_TRANSFER_DT));
		vo.setReasonCd(rec.getText(LEN_REASON_CD));
		vo.setContCnt(rec.getNumber(LEN_CONT_CNT));
		vo.setPremAmt(rec.getNumber(LEN_PREM_AMT));
		vo.setCustAgreeYn(rec.getText(LEN_CUST_AGREE_YN));
		vo.setNoticeDt(rec.getText(LEN_NOTICE_DT));
		vo.setTransferNm(rec.getText(LEN_TRANSFER_NM));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<RmContTransferVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (RmContTransferVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<RmContTransferVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<RmContTransferVO> list = new ArrayList<RmContTransferVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				RmContTransferVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(RmContTransferVO vo) {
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
	public byte[] toFile(List<RmContTransferVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
