package kr.co.nurilife.fis.gl.service;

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
 * @Class Name : GlAccountIfRecord.java
 * @Description : 계정과목 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.19     장혜린         최초생성
 * @ 2015.07.12     강민호         CSR-2015-0186 개인정보 마스킹 적용
 * @ 2020.02.24     오지은         CSR-2020-0280 금감원 지적사항 반영
 * @ 2020.05.20     윤태식         CSR-2020-0094 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class GlAccountIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FISG002";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 360;

	private static final int LEN_GUBUN = 1;
	/** 계정코드 */
	private static final int LEN_ACCT_CD = 8;
	/** 계정명 */
	private static final int LEN_ACCT_NM = 100;
	/** 상위계정 */
	private static final int LEN_UPPER_ACCT_CD = 8;
	/** 계정유형 */
	private static final int LEN_ACCT_TYPE_CD = 2;
	/** 차대구분 */
	private static final int LEN_DR_CR_CD = 1;
	/** 관리항목필수여부 */
	private static final int LEN_MGMT_ITEM_YN = 1;
	/** 예산통제여부 */
	private static final int LEN_BUDGET_CTRL_YN = 1;
	/** 사용시작일 */
	private static final int LEN_USE_START_DT = 8;
	/** 사용종료일 */
	private static final int LEN_USE_END_DT = 8;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(GlAccountVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getAcctCd(), LEN_ACCT_CD);
		rec.putText(vo.getAcctNm(), LEN_ACCT_NM);
		rec.putText(vo.getUpperAcctCd(), LEN_UPPER_ACCT_CD);
		rec.putText(vo.getAcctTypeCd(), LEN_ACCT_TYPE_CD);
		rec.putText(vo.getDrCrCd(), LEN_DR_CR_CD);
		rec.putText(vo.getMgmtItemYn(), LEN_MGMT_ITEM_YN);
		rec.putText(vo.getBudgetCtrlYn(), LEN_BUDGET_CTRL_YN);
		rec.putText(vo.getUseStartDt(), LEN_USE_START_DT);
		rec.putText(vo.getUseEndDt(), LEN_USE_END_DT);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public GlAccountVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		GlAccountVO vo = new GlAccountVO();
		vo.setAcctCd(rec.getText(LEN_ACCT_CD));
		vo.setAcctNm(rec.getText(LEN_ACCT_NM));
		vo.setUpperAcctCd(rec.getText(LEN_UPPER_ACCT_CD));
		vo.setAcctTypeCd(rec.getText(LEN_ACCT_TYPE_CD));
		vo.setDrCrCd(rec.getText(LEN_DR_CR_CD));
		vo.setMgmtItemYn(rec.getText(LEN_MGMT_ITEM_YN));
		vo.setBudgetCtrlYn(rec.getText(LEN_BUDGET_CTRL_YN));
		vo.setUseStartDt(rec.getText(LEN_USE_START_DT));
		vo.setUseEndDt(rec.getText(LEN_USE_END_DT));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<GlAccountVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (GlAccountVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<GlAccountVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<GlAccountVO> list = new ArrayList<GlAccountVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				GlAccountVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(GlAccountVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<GlAccountVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
