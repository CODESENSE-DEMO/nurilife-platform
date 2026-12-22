package kr.co.nurilife.ccs.sm.service;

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
 * @Class Name : SmTemplateIfRecord.java
 * @Description : 메시지템플릿 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     임재현         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class SmTemplateIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CCSS015";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 596;

	private static final int LEN_GUBUN = 1;
	/** 템플릿번호 */
	private static final int LEN_TEMPLATE_NO = 14;
	/** 템플릿명 */
	private static final int LEN_TEMPLATE_NM = 100;
	/** 발송채널 */
	private static final int LEN_CHANNEL_CD = 2;
	/** 템플릿내용 */
	private static final int LEN_TEMPLATE_CN = 200;
	/** 변수개수 */
	private static final int LEN_VAR_CNT = 3;
	/** 적용일자 */
	private static final int LEN_APPLY_DT = 8;
	/** 알림톡키 */
	private static final int LEN_KAKAO_KEY = 40;
	/** 대체발송여부 */
	private static final int LEN_REPLACE_YN = 1;
	/** 최대바이트 */
	private static final int LEN_MAX_BYTE = 5;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(SmTemplateVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getTemplateNo(), LEN_TEMPLATE_NO);
		rec.putText(vo.getTemplateNm(), LEN_TEMPLATE_NM);
		rec.putText(vo.getChannelCd(), LEN_CHANNEL_CD);
		rec.putText(vo.getTemplateCn(), LEN_TEMPLATE_CN);
		rec.putNumber(vo.getVarCnt(), LEN_VAR_CNT);
		rec.putText(vo.getApplyDt(), LEN_APPLY_DT);
		rec.putText(vo.getKakaoKey(), LEN_KAKAO_KEY);
		rec.putText(vo.getReplaceYn(), LEN_REPLACE_YN);
		rec.putNumber(vo.getMaxByte(), LEN_MAX_BYTE);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public SmTemplateVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		SmTemplateVO vo = new SmTemplateVO();
		vo.setTemplateNo(rec.getText(LEN_TEMPLATE_NO));
		vo.setTemplateNm(rec.getText(LEN_TEMPLATE_NM));
		vo.setChannelCd(rec.getText(LEN_CHANNEL_CD));
		vo.setTemplateCn(rec.getText(LEN_TEMPLATE_CN));
		vo.setVarCnt(rec.getNumber(LEN_VAR_CNT));
		vo.setApplyDt(rec.getText(LEN_APPLY_DT));
		vo.setKakaoKey(rec.getText(LEN_KAKAO_KEY));
		vo.setReplaceYn(rec.getText(LEN_REPLACE_YN));
		vo.setMaxByte(rec.getNumber(LEN_MAX_BYTE));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<SmTemplateVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (SmTemplateVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<SmTemplateVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<SmTemplateVO> list = new ArrayList<SmTemplateVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				SmTemplateVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(SmTemplateVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<SmTemplateVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
