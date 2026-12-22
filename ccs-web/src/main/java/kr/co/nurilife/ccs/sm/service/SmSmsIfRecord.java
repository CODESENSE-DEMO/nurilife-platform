package kr.co.nurilife.ccs.sm.service;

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
 * @Class Name : SmSmsIfRecord.java
 * @Description : 문자발송 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     장혜린         최초생성
 * @ 2021.01.19     정수진         CSR-2021-0627 차세대 전환 대응
 * @ 2022.04.25     이정민         CSR-2022-0762 예외처리 보완
 * @ 2022.09.05     최동욱         CSR-2022-0900 금감원 지적사항 반영
 * @ 2023.01.14     서준호         CSR-2023-0694 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class SmSmsIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSS013";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 549;

	private static final int LEN_GUBUN = 1;
	/** 발송번호 */
	private static final int LEN_SMS_NO = 20;
	/** 발송일자 */
	private static final int LEN_SEND_DT = 8;
	/** 발송시각 */
	private static final int LEN_SEND_TM = 6;
	/** 수신번호 */
	private static final int LEN_RECV_TEL_NO = 20;
	/** 고객명 */
	private static final int LEN_CUST_NM = 50;
	/** 템플릿코드 */
	private static final int LEN_TEMPLATE_CD = 10;
	/** 메시지내용 */
	private static final int LEN_MSG_CN = 200;
	/** 메시지유형 */
	private static final int LEN_MSG_TYPE_CD = 2;
	/** 건당금액 */
	private static final int LEN_UNIT_AMT = 7;
	/** 발송결과 */
	private static final int LEN_RESULT_CD = 2;
	/** 광고여부 */
	private static final int LEN_AD_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(SmSmsVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getSmsNo(), LEN_SMS_NO);
		rec.putText(vo.getSendDt(), LEN_SEND_DT);
		rec.putText(vo.getSendTm(), LEN_SEND_TM);
		rec.putText(vo.getRecvTelNo(), LEN_RECV_TEL_NO);
		rec.putText(vo.getCustNm(), LEN_CUST_NM);
		rec.putText(vo.getTemplateCd(), LEN_TEMPLATE_CD);
		rec.putText(vo.getMsgCn(), LEN_MSG_CN);
		rec.putText(vo.getMsgTypeCd(), LEN_MSG_TYPE_CD);
		rec.putNumber(vo.getUnitAmt(), LEN_UNIT_AMT);
		rec.putText(vo.getResultCd(), LEN_RESULT_CD);
		rec.putText(vo.getAdYn(), LEN_AD_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public SmSmsVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		SmSmsVO vo = new SmSmsVO();
		vo.setSmsNo(rec.getText(LEN_SMS_NO));
		vo.setSendDt(rec.getText(LEN_SEND_DT));
		vo.setSendTm(rec.getText(LEN_SEND_TM));
		vo.setRecvTelNo(rec.getText(LEN_RECV_TEL_NO));
		vo.setCustNm(rec.getText(LEN_CUST_NM));
		vo.setTemplateCd(rec.getText(LEN_TEMPLATE_CD));
		vo.setMsgCn(rec.getText(LEN_MSG_CN));
		vo.setMsgTypeCd(rec.getText(LEN_MSG_TYPE_CD));
		vo.setUnitAmt(rec.getNumber(LEN_UNIT_AMT));
		vo.setResultCd(rec.getText(LEN_RESULT_CD));
		vo.setAdYn(rec.getText(LEN_AD_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<SmSmsVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (SmSmsVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<SmSmsVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<SmSmsVO> list = new ArrayList<SmSmsVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				SmSmsVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(SmSmsVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getUnitAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<SmSmsVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
