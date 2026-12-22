package kr.co.nurilife.sfa.ed.service;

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
 * @Class Name : EdLicenseIfRecord.java
 * @Description : 판매자격 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     임재현         최초생성
 * @ 2016.12.01     박지영         CSR-2016-0852 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class EdLicenseIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAE017";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 423;

	private static final int LEN_GUBUN = 1;
	/** 자격번호 */
	private static final int LEN_LICENSE_NO = 20;
	/** 설계사코드 */
	private static final int LEN_AGENT_CD = 8;
	/** 설계사명 */
	private static final int LEN_AGENT_NM = 50;
	/** 자격유형 */
	private static final int LEN_LICENSE_TYPE_CD = 2;
	/** 취득일자 */
	private static final int LEN_ACQUIRE_DT = 8;
	/** 만료일자 */
	private static final int LEN_EXPIRE_DT = 8;
	/** 발급기관명 */
	private static final int LEN_ISSUE_ORG_NM = 100;
	/** 갱신횟수 */
	private static final int LEN_RENEW_CNT = 3;
	/** 변액판매가능여부 */
	private static final int LEN_VARIABLE_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(EdLicenseVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getLicenseNo(), LEN_LICENSE_NO);
		rec.putText(vo.getAgentCd(), LEN_AGENT_CD);
		rec.putText(vo.getAgentNm(), LEN_AGENT_NM);
		rec.putText(vo.getLicenseTypeCd(), LEN_LICENSE_TYPE_CD);
		rec.putText(vo.getAcquireDt(), LEN_ACQUIRE_DT);
		rec.putText(vo.getExpireDt(), LEN_EXPIRE_DT);
		rec.putText(vo.getIssueOrgNm(), LEN_ISSUE_ORG_NM);
		rec.putNumber(vo.getRenewCnt(), LEN_RENEW_CNT);
		rec.putText(vo.getVariableYn(), LEN_VARIABLE_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public EdLicenseVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		EdLicenseVO vo = new EdLicenseVO();
		vo.setLicenseNo(rec.getText(LEN_LICENSE_NO));
		vo.setAgentCd(rec.getText(LEN_AGENT_CD));
		vo.setAgentNm(rec.getText(LEN_AGENT_NM));
		vo.setLicenseTypeCd(rec.getText(LEN_LICENSE_TYPE_CD));
		vo.setAcquireDt(rec.getText(LEN_ACQUIRE_DT));
		vo.setExpireDt(rec.getText(LEN_EXPIRE_DT));
		vo.setIssueOrgNm(rec.getText(LEN_ISSUE_ORG_NM));
		vo.setRenewCnt(rec.getNumber(LEN_RENEW_CNT));
		vo.setVariableYn(rec.getText(LEN_VARIABLE_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<EdLicenseVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (EdLicenseVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<EdLicenseVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<EdLicenseVO> list = new ArrayList<EdLicenseVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				EdLicenseVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(EdLicenseVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<EdLicenseVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
