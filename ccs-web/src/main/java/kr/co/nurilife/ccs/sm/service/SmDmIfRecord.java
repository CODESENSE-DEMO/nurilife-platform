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
 * @Class Name : SmDmIfRecord.java
 * @Description : 우편발송 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     김성훈         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class SmDmIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSS014";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 540;

	private static final int LEN_GUBUN = 1;
	/** 우편번호 */
	private static final int LEN_DM_NO = 14;
	/** 발송일자 */
	private static final int LEN_SEND_DT = 8;
	/** 우편유형 */
	private static final int LEN_DM_TYPE_CD = 2;
	/** 수신자명 */
	private static final int LEN_RECV_NM = 50;
	/** 우편번호5 */
	private static final int LEN_ZIP = 6;
	/** 주소 */
	private static final int LEN_ADDR = 200;
	/** 등기번호 */
	private static final int LEN_REGISTER_NO = 20;
	/** 우편료금액 */
	private static final int LEN_POSTAGE_AMT = 8;
	/** 반송여부 */
	private static final int LEN_RETURN_YN = 1;
	/** 반송일자 */
	private static final int LEN_RETURN_DT = 8;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(SmDmVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getDmNo(), LEN_DM_NO);
		rec.putText(vo.getSendDt(), LEN_SEND_DT);
		rec.putText(vo.getDmTypeCd(), LEN_DM_TYPE_CD);
		rec.putText(vo.getRecvNm(), LEN_RECV_NM);
		rec.putText(vo.getZip(), LEN_ZIP);
		rec.putText(vo.getAddr(), LEN_ADDR);
		rec.putText(vo.getRegisterNo(), LEN_REGISTER_NO);
		rec.putNumber(vo.getPostageAmt(), LEN_POSTAGE_AMT);
		rec.putText(vo.getReturnYn(), LEN_RETURN_YN);
		rec.putText(vo.getReturnDt(), LEN_RETURN_DT);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public SmDmVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		SmDmVO vo = new SmDmVO();
		vo.setDmNo(rec.getText(LEN_DM_NO));
		vo.setSendDt(rec.getText(LEN_SEND_DT));
		vo.setDmTypeCd(rec.getText(LEN_DM_TYPE_CD));
		vo.setRecvNm(rec.getText(LEN_RECV_NM));
		vo.setZip(rec.getText(LEN_ZIP));
		vo.setAddr(rec.getText(LEN_ADDR));
		vo.setRegisterNo(rec.getText(LEN_REGISTER_NO));
		vo.setPostageAmt(rec.getNumber(LEN_POSTAGE_AMT));
		vo.setReturnYn(rec.getText(LEN_RETURN_YN));
		vo.setReturnDt(rec.getText(LEN_RETURN_DT));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<SmDmVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (SmDmVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<SmDmVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<SmDmVO> list = new ArrayList<SmDmVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				SmDmVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(SmDmVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getPostageAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<SmDmVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
