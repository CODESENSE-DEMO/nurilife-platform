package kr.co.nurilife.dws.ft.service;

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
 * @Class Name : FtFactPremiumIfRecord.java
 * @Description : 수입보험료팩트 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.04     임재현         최초생성
 * @ 2019.03.15     조은비         CSR-2019-0439 차세대 전환 대응
 * @ 2019.04.23     윤태식         CSR-2019-0467 성능 개선(인덱스 힌트 추가)
 * @ 2020.10.14     박지영         CSR-2020-0215 차세대 전환 대응
 * @ 2022.04.19     조은비         CSR-2022-0878 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class FtFactPremiumIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "DWSF009";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 422;

	private static final int LEN_GUBUN = 1;
	/** 팩트번호 */
	private static final int LEN_FACT_PREM_NO = 20;
	/** 기준일자 */
	private static final int LEN_BASE_DT = 8;
	/** 상품키 */
	private static final int LEN_PROD_KEY = 14;
	/** 채널 */
	private static final int LEN_CHANNEL_CD = 2;
	/** 보험료구분명 */
	private static final int LEN_PREM_NM = 100;
	/** 초회보험료금액 */
	private static final int LEN_FIRST_PREM_AMT = 15;
	/** 계속보험료금액 */
	private static final int LEN_CONT_PREM_AMT = 15;
	/** 미수보험료금액 */
	private static final int LEN_UNPAID_AMT = 15;
	/** 납입건수 */
	private static final int LEN_PAY_CNT = 9;
	/** 조정여부 */
	private static final int LEN_ADJUST_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(FtFactPremiumVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getFactPremNo(), LEN_FACT_PREM_NO);
		rec.putText(vo.getBaseDt(), LEN_BASE_DT);
		rec.putText(vo.getProdKey(), LEN_PROD_KEY);
		rec.putText(vo.getChannelCd(), LEN_CHANNEL_CD);
		rec.putText(vo.getPremNm(), LEN_PREM_NM);
		rec.putNumber(vo.getFirstPremAmt(), LEN_FIRST_PREM_AMT);
		rec.putNumber(vo.getContPremAmt(), LEN_CONT_PREM_AMT);
		rec.putNumber(vo.getUnpaidAmt(), LEN_UNPAID_AMT);
		rec.putNumber(vo.getPayCnt(), LEN_PAY_CNT);
		rec.putText(vo.getAdjustYn(), LEN_ADJUST_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public FtFactPremiumVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		FtFactPremiumVO vo = new FtFactPremiumVO();
		vo.setFactPremNo(rec.getText(LEN_FACT_PREM_NO));
		vo.setBaseDt(rec.getText(LEN_BASE_DT));
		vo.setProdKey(rec.getText(LEN_PROD_KEY));
		vo.setChannelCd(rec.getText(LEN_CHANNEL_CD));
		vo.setPremNm(rec.getText(LEN_PREM_NM));
		vo.setFirstPremAmt(rec.getNumber(LEN_FIRST_PREM_AMT));
		vo.setContPremAmt(rec.getNumber(LEN_CONT_PREM_AMT));
		vo.setUnpaidAmt(rec.getNumber(LEN_UNPAID_AMT));
		vo.setPayCnt(rec.getNumber(LEN_PAY_CNT));
		vo.setAdjustYn(rec.getText(LEN_ADJUST_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<FtFactPremiumVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (FtFactPremiumVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<FtFactPremiumVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<FtFactPremiumVO> list = new ArrayList<FtFactPremiumVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				FtFactPremiumVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(FtFactPremiumVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getFirstPremAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<FtFactPremiumVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
