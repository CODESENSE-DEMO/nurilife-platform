package kr.co.nurilife.fis.fa.service;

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
 * @Class Name : FaAssetIfRecord.java
 * @Description : 고정자산 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     최동욱         최초생성
 * @ 2020.01.01     강민호         CSR-2020-0424 컬럼 추가에 따른 수정
 * @ 2020.06.26     윤태식         CSR-2020-0304 검색조건 기본값 변경
 * @ 2024.01.23     권혁진         CSR-2024-0432 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class FaAssetIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FISF010";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 498;

	private static final int LEN_GUBUN = 1;
	/** 자산번호 */
	private static final int LEN_ASSET_NO = 14;
	/** 자산명 */
	private static final int LEN_ASSET_NM = 100;
	/** 자산유형 */
	private static final int LEN_ASSET_TYPE_CD = 2;
	/** 취득일자 */
	private static final int LEN_ACQUIRE_DT = 8;
	/** 취득금액 */
	private static final int LEN_ACQUIRE_AMT = 15;
	/** 잔존금액 */
	private static final int LEN_RESIDUAL_AMT = 15;
	/** 내용연수 */
	private static final int LEN_USEFUL_YY = 3;
	/** 상각방법 */
	private static final int LEN_DEPR_METHOD_CD = 2;
	/** 상각누계금액 */
	private static final int LEN_DEPR_ACCUM_AMT = 15;
	/** 설치장소 */
	private static final int LEN_LOCATION_NM = 100;
	/** 보험가입여부 */
	private static final int LEN_INSURE_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(FaAssetVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getAssetNo(), LEN_ASSET_NO);
		rec.putText(vo.getAssetNm(), LEN_ASSET_NM);
		rec.putText(vo.getAssetTypeCd(), LEN_ASSET_TYPE_CD);
		rec.putText(vo.getAcquireDt(), LEN_ACQUIRE_DT);
		rec.putNumber(vo.getAcquireAmt(), LEN_ACQUIRE_AMT);
		rec.putNumber(vo.getResidualAmt(), LEN_RESIDUAL_AMT);
		rec.putNumber(vo.getUsefulYy(), LEN_USEFUL_YY);
		rec.putText(vo.getDeprMethodCd(), LEN_DEPR_METHOD_CD);
		rec.putNumber(vo.getDeprAccumAmt(), LEN_DEPR_ACCUM_AMT);
		rec.putText(vo.getLocationNm(), LEN_LOCATION_NM);
		rec.putText(vo.getInsureYn(), LEN_INSURE_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public FaAssetVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		FaAssetVO vo = new FaAssetVO();
		vo.setAssetNo(rec.getText(LEN_ASSET_NO));
		vo.setAssetNm(rec.getText(LEN_ASSET_NM));
		vo.setAssetTypeCd(rec.getText(LEN_ASSET_TYPE_CD));
		vo.setAcquireDt(rec.getText(LEN_ACQUIRE_DT));
		vo.setAcquireAmt(rec.getNumber(LEN_ACQUIRE_AMT));
		vo.setResidualAmt(rec.getNumber(LEN_RESIDUAL_AMT));
		vo.setUsefulYy(rec.getNumber(LEN_USEFUL_YY));
		vo.setDeprMethodCd(rec.getText(LEN_DEPR_METHOD_CD));
		vo.setDeprAccumAmt(rec.getNumber(LEN_DEPR_ACCUM_AMT));
		vo.setLocationNm(rec.getText(LEN_LOCATION_NM));
		vo.setInsureYn(rec.getText(LEN_INSURE_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<FaAssetVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (FaAssetVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<FaAssetVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<FaAssetVO> list = new ArrayList<FaAssetVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				FaAssetVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(FaAssetVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getAcquireAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<FaAssetVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
