package kr.co.nurilife.dws.st.service;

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
 * @Class Name : StSourceFileIfRecord.java
 * @Description : 원천파일 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     오지은         최초생성
 * @ 2021.05.19     강민호         CSR-2021-0565 운영 오류 수정
 * @ 2021.09.28     이정민         CSR-2021-0492 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class StSourceFileIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "DWSS002";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 455;

	private static final int LEN_GUBUN = 1;
	/** 원천파일번호 */
	private static final int LEN_SRC_FILE_NO = 14;
	/** 파일명 */
	private static final int LEN_FILE_NM = 100;
	/** 원천시스템 */
	private static final int LEN_SRC_SYS_CD = 6;
	/** 수신일자 */
	private static final int LEN_RECEIVE_DT = 8;
	/** 라인수 */
	private static final int LEN_LINE_CNT = 12;
	/** 파일크기 */
	private static final int LEN_FILE_SIZE = 15;
	/** 체크섬 */
	private static final int LEN_CHECKSUM_VAL = 64;
	/** 인코딩 */
	private static final int LEN_ENCODING_CD = 2;
	/** 레이아웃버전 */
	private static final int LEN_LAYOUT_VER = 10;
	/** 압축여부 */
	private static final int LEN_COMPRESS_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(StSourceFileVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getSrcFileNo(), LEN_SRC_FILE_NO);
		rec.putText(vo.getFileNm(), LEN_FILE_NM);
		rec.putText(vo.getSrcSysCd(), LEN_SRC_SYS_CD);
		rec.putText(vo.getReceiveDt(), LEN_RECEIVE_DT);
		rec.putNumber(vo.getLineCnt(), LEN_LINE_CNT);
		rec.putNumber(vo.getFileSize(), LEN_FILE_SIZE);
		rec.putText(vo.getChecksumVal(), LEN_CHECKSUM_VAL);
		rec.putText(vo.getEncodingCd(), LEN_ENCODING_CD);
		rec.putText(vo.getLayoutVer(), LEN_LAYOUT_VER);
		rec.putText(vo.getCompressYn(), LEN_COMPRESS_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public StSourceFileVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		StSourceFileVO vo = new StSourceFileVO();
		vo.setSrcFileNo(rec.getText(LEN_SRC_FILE_NO));
		vo.setFileNm(rec.getText(LEN_FILE_NM));
		vo.setSrcSysCd(rec.getText(LEN_SRC_SYS_CD));
		vo.setReceiveDt(rec.getText(LEN_RECEIVE_DT));
		vo.setLineCnt(rec.getNumber(LEN_LINE_CNT));
		vo.setFileSize(rec.getNumber(LEN_FILE_SIZE));
		vo.setChecksumVal(rec.getText(LEN_CHECKSUM_VAL));
		vo.setEncodingCd(rec.getText(LEN_ENCODING_CD));
		vo.setLayoutVer(rec.getText(LEN_LAYOUT_VER));
		vo.setCompressYn(rec.getText(LEN_COMPRESS_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<StSourceFileVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (StSourceFileVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<StSourceFileVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<StSourceFileVO> list = new ArrayList<StSourceFileVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				StSourceFileVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(StSourceFileVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<StSourceFileVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
