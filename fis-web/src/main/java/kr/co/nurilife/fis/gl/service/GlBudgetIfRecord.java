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
 * @Class Name : GlBudgetIfRecord.java
 * @Description : 예산 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     임재현         최초생성
 * @ 2014.07.26     강민호         CSR-2014-0414 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class GlBudgetIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FISG003";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 414;

	private static final int LEN_GUBUN = 1;
	/** 예산번호 */
	private static final int LEN_BUDGET_NO = 14;
	/** 예산연도 */
	private static final int LEN_BUDGET_YY = 4;
	/** 부서코드 */
	private static final int LEN_DEPT_CD = 10;
	/** 계정코드 */
	private static final int LEN_ACCT_CD = 8;
	/** 예산명 */
	private static final int LEN_BUDGET_NM = 100;
	/** 최초예산액 */
	private static final int LEN_ORG_BUDGET_AMT = 15;
	/** 추경예산액 */
	private static final int LEN_ADD_BUDGET_AMT = 15;
	/** 집행금액 */
	private static final int LEN_USED_AMT = 15;
	/** 통제방식 */
	private static final int LEN_CTRL_TYPE_CD = 2;
	/** 적용일자 */
	private static final int LEN_APPLY_DT = 8;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(GlBudgetVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getBudgetNo(), LEN_BUDGET_NO);
		rec.putText(vo.getBudgetYy(), LEN_BUDGET_YY);
		rec.putText(vo.getDeptCd(), LEN_DEPT_CD);
		rec.putText(vo.getAcctCd(), LEN_ACCT_CD);
		rec.putText(vo.getBudgetNm(), LEN_BUDGET_NM);
		rec.putNumber(vo.getOrgBudgetAmt(), LEN_ORG_BUDGET_AMT);
		rec.putNumber(vo.getAddBudgetAmt(), LEN_ADD_BUDGET_AMT);
		rec.putNumber(vo.getUsedAmt(), LEN_USED_AMT);
		rec.putText(vo.getCtrlTypeCd(), LEN_CTRL_TYPE_CD);
		rec.putText(vo.getApplyDt(), LEN_APPLY_DT);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public GlBudgetVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		GlBudgetVO vo = new GlBudgetVO();
		vo.setBudgetNo(rec.getText(LEN_BUDGET_NO));
		vo.setBudgetYy(rec.getText(LEN_BUDGET_YY));
		vo.setDeptCd(rec.getText(LEN_DEPT_CD));
		vo.setAcctCd(rec.getText(LEN_ACCT_CD));
		vo.setBudgetNm(rec.getText(LEN_BUDGET_NM));
		vo.setOrgBudgetAmt(rec.getNumber(LEN_ORG_BUDGET_AMT));
		vo.setAddBudgetAmt(rec.getNumber(LEN_ADD_BUDGET_AMT));
		vo.setUsedAmt(rec.getNumber(LEN_USED_AMT));
		vo.setCtrlTypeCd(rec.getText(LEN_CTRL_TYPE_CD));
		vo.setApplyDt(rec.getText(LEN_APPLY_DT));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<GlBudgetVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (GlBudgetVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<GlBudgetVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<GlBudgetVO> list = new ArrayList<GlBudgetVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				GlBudgetVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(GlBudgetVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getOrgBudgetAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<GlBudgetVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
