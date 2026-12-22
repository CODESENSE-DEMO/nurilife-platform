package kr.co.nurilife.sfa.pf.service;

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
 * @Class Name : PfAwardIfRecord.java
 * @Description : 시상 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.01     정수진         최초생성
 * @ 2018.09.22     황보람         CSR-2018-0423 개인정보 마스킹 적용
 * @ 2021.04.28     서준호         CSR-2021-0216 신규 상품 대응
 * @ 2022.01.01     황보람         CSR-2022-0630 금감원 지적사항 반영
 * @ 2022.04.12     윤태식         CSR-2022-0434 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PfAwardIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAP014";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 442;

	private static final int LEN_GUBUN = 1;
	/** 시상번호 */
	private static final int LEN_AWARD_NO = 14;
	/** 시상명 */
	private static final int LEN_AWARD_NM = 100;
	/** 설계사코드 */
	private static final int LEN_AGENT_CD = 8;
	/** 설계사명 */
	private static final int LEN_AGENT_NM = 50;
	/** 시책번호 */
	private static final int LEN_PROMO_NO = 14;
	/** 시상일자 */
	private static final int LEN_AWARD_DT = 8;
	/** 시상유형 */
	private static final int LEN_AWARD_TYPE_CD = 2;
	/** 시상금액 */
	private static final int LEN_AWARD_AMT = 12;
	/** 원천세액금액 */
	private static final int LEN_TAX_AMT = 10;
	/** 수령여부 */
	private static final int LEN_RECEIVE_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(PfAwardVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getAwardNo(), LEN_AWARD_NO);
		rec.putText(vo.getAwardNm(), LEN_AWARD_NM);
		rec.putText(vo.getAgentCd(), LEN_AGENT_CD);
		rec.putText(vo.getAgentNm(), LEN_AGENT_NM);
		rec.putText(vo.getPromoNo(), LEN_PROMO_NO);
		rec.putText(vo.getAwardDt(), LEN_AWARD_DT);
		rec.putText(vo.getAwardTypeCd(), LEN_AWARD_TYPE_CD);
		rec.putNumber(vo.getAwardAmt(), LEN_AWARD_AMT);
		rec.putNumber(vo.getTaxAmt(), LEN_TAX_AMT);
		rec.putText(vo.getReceiveYn(), LEN_RECEIVE_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public PfAwardVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		PfAwardVO vo = new PfAwardVO();
		vo.setAwardNo(rec.getText(LEN_AWARD_NO));
		vo.setAwardNm(rec.getText(LEN_AWARD_NM));
		vo.setAgentCd(rec.getText(LEN_AGENT_CD));
		vo.setAgentNm(rec.getText(LEN_AGENT_NM));
		vo.setPromoNo(rec.getText(LEN_PROMO_NO));
		vo.setAwardDt(rec.getText(LEN_AWARD_DT));
		vo.setAwardTypeCd(rec.getText(LEN_AWARD_TYPE_CD));
		vo.setAwardAmt(rec.getNumber(LEN_AWARD_AMT));
		vo.setTaxAmt(rec.getNumber(LEN_TAX_AMT));
		vo.setReceiveYn(rec.getText(LEN_RECEIVE_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<PfAwardVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (PfAwardVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<PfAwardVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<PfAwardVO> list = new ArrayList<PfAwardVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				PfAwardVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(PfAwardVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getAwardAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<PfAwardVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
