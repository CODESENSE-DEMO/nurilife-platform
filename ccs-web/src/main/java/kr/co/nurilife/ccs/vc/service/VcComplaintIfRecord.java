package kr.co.nurilife.ccs.vc.service;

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
 * @Class Name : VcComplaintIfRecord.java
 * @Description : 민원 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.15     이정민         최초생성
 * @ 2014.11.20     조은비         CSR-2014-0189 페이징 오류 수정
 * @ 2020.08.06     권혁진         CSR-2020-0369 금감원 지적사항 반영
 * @ 2021.09.26     조은비         CSR-2021-0429 운영 오류 수정
 * @ 2023.11.15     박지영         CSR-2023-0131 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class VcComplaintIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSV005";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 556;

	private static final int LEN_GUBUN = 1;
	/** 민원번호 */
	private static final int LEN_COMPLAINT_NO = 14;
	/** 접수일자 */
	private static final int LEN_RECEIVE_DT = 8;
	/** 민원인명 */
	private static final int LEN_COMPLAINER_NM = 50;
	/** 전화번호 */
	private static final int LEN_TEL_NO = 20;
	/** 민원유형 */
	private static final int LEN_COMPLAINT_TYPE_CD = 2;
	/** 접수경로 */
	private static final int LEN_CHANNEL_CD = 2;
	/** 관련계약번호 */
	private static final int LEN_CONT_NO = 14;
	/** 처리기한일자 */
	private static final int LEN_DUE_DT = 8;
	/** 요구금액 */
	private static final int LEN_CLAIM_AMT = 13;
	/** 민원제목 */
	private static final int LEN_COMPLAINT_NM = 200;
	/** 금감원접수여부 */
	private static final int LEN_FSS_YN = 1;
	/** 반복민원여부 */
	private static final int LEN_REPEAT_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(VcComplaintVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getComplaintNo(), LEN_COMPLAINT_NO);
		rec.putText(vo.getReceiveDt(), LEN_RECEIVE_DT);
		rec.putText(vo.getComplainerNm(), LEN_COMPLAINER_NM);
		rec.putText(vo.getTelNo(), LEN_TEL_NO);
		rec.putText(vo.getComplaintTypeCd(), LEN_COMPLAINT_TYPE_CD);
		rec.putText(vo.getChannelCd(), LEN_CHANNEL_CD);
		rec.putText(vo.getContNo(), LEN_CONT_NO);
		rec.putText(vo.getDueDt(), LEN_DUE_DT);
		rec.putNumber(vo.getClaimAmt(), LEN_CLAIM_AMT);
		rec.putText(vo.getComplaintNm(), LEN_COMPLAINT_NM);
		rec.putText(vo.getFssYn(), LEN_FSS_YN);
		rec.putText(vo.getRepeatYn(), LEN_REPEAT_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public VcComplaintVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		VcComplaintVO vo = new VcComplaintVO();
		vo.setComplaintNo(rec.getText(LEN_COMPLAINT_NO));
		vo.setReceiveDt(rec.getText(LEN_RECEIVE_DT));
		vo.setComplainerNm(rec.getText(LEN_COMPLAINER_NM));
		vo.setTelNo(rec.getText(LEN_TEL_NO));
		vo.setComplaintTypeCd(rec.getText(LEN_COMPLAINT_TYPE_CD));
		vo.setChannelCd(rec.getText(LEN_CHANNEL_CD));
		vo.setContNo(rec.getText(LEN_CONT_NO));
		vo.setDueDt(rec.getText(LEN_DUE_DT));
		vo.setClaimAmt(rec.getNumber(LEN_CLAIM_AMT));
		vo.setComplaintNm(rec.getText(LEN_COMPLAINT_NM));
		vo.setFssYn(rec.getText(LEN_FSS_YN));
		vo.setRepeatYn(rec.getText(LEN_REPEAT_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<VcComplaintVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (VcComplaintVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<VcComplaintVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<VcComplaintVO> list = new ArrayList<VcComplaintVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				VcComplaintVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(VcComplaintVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getClaimAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<VcComplaintVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
