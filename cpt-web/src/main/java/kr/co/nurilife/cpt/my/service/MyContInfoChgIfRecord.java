package kr.co.nurilife.cpt.my.service;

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
 * @Class Name : MyContInfoChgIfRecord.java
 * @Description : 계약정보변경 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     한승우         최초생성
 * @ 2019.07.21     이정민         CSR-2019-0003 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class MyContInfoChgIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CPTM004";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 734;

	private static final int LEN_GUBUN = 1;
	/** 변경신청번호 */
	private static final int LEN_CHG_REQ_NO = 14;
	/** 계약번호 */
	private static final int LEN_CONT_NO = 14;
	/** 회원번호 */
	private static final int LEN_MEMBER_NO = 14;
	/** 계약자명 */
	private static final int LEN_CONTRACTOR_NM = 50;
	/** 변경항목 */
	private static final int LEN_CHG_ITEM_CD = 2;
	/** 변경전값 */
	private static final int LEN_BEF_VALUE_CN = 200;
	/** 변경후값 */
	private static final int LEN_AFT_VALUE_CN = 200;
	/** 신청일자 */
	private static final int LEN_REQ_DT = 8;
	/** 적용일자 */
	private static final int LEN_APPLY_DT = 8;
	/** 서류필요여부 */
	private static final int LEN_DOC_NEED_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(MyContInfoChgVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getChgReqNo(), LEN_CHG_REQ_NO);
		rec.putText(vo.getContNo(), LEN_CONT_NO);
		rec.putText(vo.getMemberNo(), LEN_MEMBER_NO);
		rec.putText(vo.getContractorNm(), LEN_CONTRACTOR_NM);
		rec.putText(vo.getChgItemCd(), LEN_CHG_ITEM_CD);
		rec.putText(vo.getBefValueCn(), LEN_BEF_VALUE_CN);
		rec.putText(vo.getAftValueCn(), LEN_AFT_VALUE_CN);
		rec.putText(vo.getReqDt(), LEN_REQ_DT);
		rec.putText(vo.getApplyDt(), LEN_APPLY_DT);
		rec.putText(vo.getDocNeedYn(), LEN_DOC_NEED_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public MyContInfoChgVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		MyContInfoChgVO vo = new MyContInfoChgVO();
		vo.setChgReqNo(rec.getText(LEN_CHG_REQ_NO));
		vo.setContNo(rec.getText(LEN_CONT_NO));
		vo.setMemberNo(rec.getText(LEN_MEMBER_NO));
		vo.setContractorNm(rec.getText(LEN_CONTRACTOR_NM));
		vo.setChgItemCd(rec.getText(LEN_CHG_ITEM_CD));
		vo.setBefValueCn(rec.getText(LEN_BEF_VALUE_CN));
		vo.setAftValueCn(rec.getText(LEN_AFT_VALUE_CN));
		vo.setReqDt(rec.getText(LEN_REQ_DT));
		vo.setApplyDt(rec.getText(LEN_APPLY_DT));
		vo.setDocNeedYn(rec.getText(LEN_DOC_NEED_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<MyContInfoChgVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (MyContInfoChgVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<MyContInfoChgVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<MyContInfoChgVO> list = new ArrayList<MyContInfoChgVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				MyContInfoChgVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(MyContInfoChgVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<MyContInfoChgVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
