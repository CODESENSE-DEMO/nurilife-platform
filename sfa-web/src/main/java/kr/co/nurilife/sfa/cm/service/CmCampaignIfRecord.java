package kr.co.nurilife.sfa.cm.service;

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
 * @Class Name : CmCampaignIfRecord.java
 * @Description : 캠페인 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     황보람         최초생성
 * @ 2016.07.17     오지은         CSR-2016-0413 페이징 오류 수정
 * @ 2019.06.16     신미경         CSR-2019-0068 예외처리 보완
 * @ 2019.12.13     임재현         CSR-2019-0453 상품 개정 반영
 * @ 2022.03.04     이정민         CSR-2022-0621 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CmCampaignIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAC008";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 413;

	private static final int LEN_GUBUN = 1;
	/** 캠페인번호 */
	private static final int LEN_CAMP_NO = 14;
	/** 캠페인명 */
	private static final int LEN_CAMP_NM = 100;
	/** 캠페인유형 */
	private static final int LEN_CAMP_TYPE_CD = 2;
	/** 시작일자 */
	private static final int LEN_START_DT = 8;
	/** 종료일자 */
	private static final int LEN_END_DT = 8;
	/** 대상건수 */
	private static final int LEN_TARGET_CNT = 9;
	/** 예산금액 */
	private static final int LEN_BUDGET_AMT = 13;
	/** 집행금액 */
	private static final int LEN_USED_AMT = 13;
	/** 목표달성률 */
	private static final int LEN_GOAL_RATE = 10;
	/** 주관부서 */
	private static final int LEN_OWNER_DEPT_CD = 10;
	/** 접촉제한횟수 */
	private static final int LEN_CONTACT_LIMIT_CNT = 3;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(CmCampaignVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getCampNo(), LEN_CAMP_NO);
		rec.putText(vo.getCampNm(), LEN_CAMP_NM);
		rec.putText(vo.getCampTypeCd(), LEN_CAMP_TYPE_CD);
		rec.putText(vo.getStartDt(), LEN_START_DT);
		rec.putText(vo.getEndDt(), LEN_END_DT);
		rec.putNumber(vo.getTargetCnt(), LEN_TARGET_CNT);
		rec.putNumber(vo.getBudgetAmt(), LEN_BUDGET_AMT);
		rec.putNumber(vo.getUsedAmt(), LEN_USED_AMT);
		rec.putNumber(vo.getGoalRate(), LEN_GOAL_RATE);
		rec.putText(vo.getOwnerDeptCd(), LEN_OWNER_DEPT_CD);
		rec.putNumber(vo.getContactLimitCnt(), LEN_CONTACT_LIMIT_CNT);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public CmCampaignVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		CmCampaignVO vo = new CmCampaignVO();
		vo.setCampNo(rec.getText(LEN_CAMP_NO));
		vo.setCampNm(rec.getText(LEN_CAMP_NM));
		vo.setCampTypeCd(rec.getText(LEN_CAMP_TYPE_CD));
		vo.setStartDt(rec.getText(LEN_START_DT));
		vo.setEndDt(rec.getText(LEN_END_DT));
		vo.setTargetCnt(rec.getNumber(LEN_TARGET_CNT));
		vo.setBudgetAmt(rec.getNumber(LEN_BUDGET_AMT));
		vo.setUsedAmt(rec.getNumber(LEN_USED_AMT));
		vo.setGoalRate(rec.getNumber(LEN_GOAL_RATE));
		vo.setOwnerDeptCd(rec.getText(LEN_OWNER_DEPT_CD));
		vo.setContactLimitCnt(rec.getNumber(LEN_CONTACT_LIMIT_CNT));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<CmCampaignVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (CmCampaignVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<CmCampaignVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<CmCampaignVO> list = new ArrayList<CmCampaignVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				CmCampaignVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(CmCampaignVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getBudgetAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<CmCampaignVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
