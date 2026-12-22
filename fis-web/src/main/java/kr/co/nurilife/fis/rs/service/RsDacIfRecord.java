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
 * @Class Name : RsDacIfRecord.java
 * @Description : 이연신계약비 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.27     서준호         최초생성
 * @ 2018.12.20     장혜린         CSR-2018-0165 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class RsDacIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FISR017";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 306;

	private static final int LEN_GUBUN = 1;
	/** 이연번호 */
	private static final int LEN_DAC_NO = 14;
	/** 계약년월 */
	private static final int LEN_CONT_YM = 6;
	/** 상품코드 */
	private static final int LEN_PROD_CD = 5;
	/** 이연금액 */
	private static final int LEN_DEFER_AMT = 15;
	/** 상각금액 */
	private static final int LEN_AMORT_AMT = 15;
	/** 미상각금액 */
	private static final int LEN_REMAIN_AMT = 15;
	/** 상각개월수 */
	private static final int LEN_AMORT_MM = 4;
	/** 상각시작일자 */
	private static final int LEN_START_DT = 8;
	/** 해약일시상각여부 */
	private static final int LEN_LAPSE_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(RsDacVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getDacNo(), LEN_DAC_NO);
		rec.putText(vo.getContYm(), LEN_CONT_YM);
		rec.putText(vo.getProdCd(), LEN_PROD_CD);
		rec.putNumber(vo.getDeferAmt(), LEN_DEFER_AMT);
		rec.putNumber(vo.getAmortAmt(), LEN_AMORT_AMT);
		rec.putNumber(vo.getRemainAmt(), LEN_REMAIN_AMT);
		rec.putNumber(vo.getAmortMm(), LEN_AMORT_MM);
		rec.putText(vo.getStartDt(), LEN_START_DT);
		rec.putText(vo.getLapseYn(), LEN_LAPSE_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public RsDacVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		RsDacVO vo = new RsDacVO();
		vo.setDacNo(rec.getText(LEN_DAC_NO));
		vo.setContYm(rec.getText(LEN_CONT_YM));
		vo.setProdCd(rec.getText(LEN_PROD_CD));
		vo.setDeferAmt(rec.getNumber(LEN_DEFER_AMT));
		vo.setAmortAmt(rec.getNumber(LEN_AMORT_AMT));
		vo.setRemainAmt(rec.getNumber(LEN_REMAIN_AMT));
		vo.setAmortMm(rec.getNumber(LEN_AMORT_MM));
		vo.setStartDt(rec.getText(LEN_START_DT));
		vo.setLapseYn(rec.getText(LEN_LAPSE_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<RsDacVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (RsDacVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<RsDacVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<RsDacVO> list = new ArrayList<RsDacVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				RsDacVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(RsDacVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getDeferAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<RsDacVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
