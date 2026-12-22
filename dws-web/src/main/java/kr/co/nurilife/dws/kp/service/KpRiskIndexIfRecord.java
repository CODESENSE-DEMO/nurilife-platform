package kr.co.nurilife.dws.kp.service;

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
 * @Class Name : KpRiskIndexIfRecord.java
 * @Description : 리스크지표 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.09     한승우         최초생성
 * @ 2020.05.18     최동욱         CSR-2020-0412 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class KpRiskIndexIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "DWSK015";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 413;

	private static final int LEN_GUBUN = 1;
	/** 리스크번호 */
	private static final int LEN_RISK_NO = 14;
	/** 리스크명 */
	private static final int LEN_RISK_NM = 100;
	/** 리스크유형 */
	private static final int LEN_RISK_TYPE_CD = 2;
	/** 기준일자 */
	private static final int LEN_BASE_DT = 8;
	/** 익스포저금액 */
	private static final int LEN_EXPOSURE_AMT = 15;
	/** 요구자본금액 */
	private static final int LEN_RISK_AMT = 15;
	/** 한도금액 */
	private static final int LEN_LIMIT_AMT = 15;
	/** 한도소진율 */
	private static final int LEN_USAGE_RATE = 10;
	/** 신뢰수준율 */
	private static final int LEN_CONFIDENCE_RATE = 10;
	/** 한도초과여부 */
	private static final int LEN_BREACH_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(KpRiskIndexVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getRiskNo(), LEN_RISK_NO);
		rec.putText(vo.getRiskNm(), LEN_RISK_NM);
		rec.putText(vo.getRiskTypeCd(), LEN_RISK_TYPE_CD);
		rec.putText(vo.getBaseDt(), LEN_BASE_DT);
		rec.putNumber(vo.getExposureAmt(), LEN_EXPOSURE_AMT);
		rec.putNumber(vo.getRiskAmt(), LEN_RISK_AMT);
		rec.putNumber(vo.getLimitAmt(), LEN_LIMIT_AMT);
		rec.putNumber(vo.getUsageRate(), LEN_USAGE_RATE);
		rec.putNumber(vo.getConfidenceRate(), LEN_CONFIDENCE_RATE);
		rec.putText(vo.getBreachYn(), LEN_BREACH_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public KpRiskIndexVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		KpRiskIndexVO vo = new KpRiskIndexVO();
		vo.setRiskNo(rec.getText(LEN_RISK_NO));
		vo.setRiskNm(rec.getText(LEN_RISK_NM));
		vo.setRiskTypeCd(rec.getText(LEN_RISK_TYPE_CD));
		vo.setBaseDt(rec.getText(LEN_BASE_DT));
		vo.setExposureAmt(rec.getNumber(LEN_EXPOSURE_AMT));
		vo.setRiskAmt(rec.getNumber(LEN_RISK_AMT));
		vo.setLimitAmt(rec.getNumber(LEN_LIMIT_AMT));
		vo.setUsageRate(rec.getNumber(LEN_USAGE_RATE));
		vo.setConfidenceRate(rec.getNumber(LEN_CONFIDENCE_RATE));
		vo.setBreachYn(rec.getText(LEN_BREACH_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<KpRiskIndexVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (KpRiskIndexVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<KpRiskIndexVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<KpRiskIndexVO> list = new ArrayList<KpRiskIndexVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				KpRiskIndexVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(KpRiskIndexVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getExposureAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<KpRiskIndexVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
