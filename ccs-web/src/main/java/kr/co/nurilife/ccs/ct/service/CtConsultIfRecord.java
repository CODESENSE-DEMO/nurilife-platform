package kr.co.nurilife.ccs.ct.service;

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
 * @Class Name : CtConsultIfRecord.java
 * @Description : 상담이력 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.19     황보람         최초생성
 * @ 2020.07.20     박지영         CSR-2020-0237 금감원 지적사항 반영
 * @ 2024.12.23     조은비         CSR-2024-0255 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CtConsultIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSC009";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 550;

	private static final int LEN_GUBUN = 1;
	/** 상담번호 */
	private static final int LEN_CONSULT_NO = 14;
	/** 상담일자 */
	private static final int LEN_CONSULT_DT = 8;
	/** 고객번호 */
	private static final int LEN_CUST_NO = 10;
	/** 고객명 */
	private static final int LEN_CUST_NM = 50;
	/** 계약번호 */
	private static final int LEN_CONT_NO = 14;
	/** 상담유형 */
	private static final int LEN_CONSULT_TYPE_CD = 2;
	/** 상담내용 */
	private static final int LEN_CONSULT_CN = 200;
	/** 상담원ID */
	private static final int LEN_AGENT_ID = 20;
	/** 재연락일자 */
	private static final int LEN_RE_CONTACT_DT = 8;
	/** 본인확인여부 */
	private static final int LEN_AUTH_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(CtConsultVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getConsultNo(), LEN_CONSULT_NO);
		rec.putText(vo.getConsultDt(), LEN_CONSULT_DT);
		rec.putText(vo.getCustNo(), LEN_CUST_NO);
		rec.putText(vo.getCustNm(), LEN_CUST_NM);
		rec.putText(vo.getContNo(), LEN_CONT_NO);
		rec.putText(vo.getConsultTypeCd(), LEN_CONSULT_TYPE_CD);
		rec.putText(vo.getConsultCn(), LEN_CONSULT_CN);
		rec.putText(vo.getAgentId(), LEN_AGENT_ID);
		rec.putText(vo.getReContactDt(), LEN_RE_CONTACT_DT);
		rec.putText(vo.getAuthYn(), LEN_AUTH_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public CtConsultVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		CtConsultVO vo = new CtConsultVO();
		vo.setConsultNo(rec.getText(LEN_CONSULT_NO));
		vo.setConsultDt(rec.getText(LEN_CONSULT_DT));
		vo.setCustNo(rec.getText(LEN_CUST_NO));
		vo.setCustNm(rec.getText(LEN_CUST_NM));
		vo.setContNo(rec.getText(LEN_CONT_NO));
		vo.setConsultTypeCd(rec.getText(LEN_CONSULT_TYPE_CD));
		vo.setConsultCn(rec.getText(LEN_CONSULT_CN));
		vo.setAgentId(rec.getText(LEN_AGENT_ID));
		vo.setReContactDt(rec.getText(LEN_RE_CONTACT_DT));
		vo.setAuthYn(rec.getText(LEN_AUTH_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<CtConsultVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (CtConsultVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<CtConsultVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<CtConsultVO> list = new ArrayList<CtConsultVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				CtConsultVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(CtConsultVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<CtConsultVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
