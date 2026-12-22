package kr.co.nurilife.cpt.mb.service;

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
 * @Class Name : MbDeviceIfRecord.java
 * @Description : 등록기기 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     한승우         최초생성
 * @ 2020.02.28     오지은         CSR-2020-0222 화면 항목 변경
 * @ 2022.08.04     장혜린         CSR-2022-0689 개인정보 마스킹 적용
 * @ 2024.08.16     박지영         CSR-2024-0419 권한 체크 추가
 * @ 2024.09.17     조은비         CSR-2024-0178 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class MbDeviceIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "CPTM003";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 390;

	private static final int LEN_GUBUN = 1;
	/** 기기번호 */
	private static final int LEN_DEVICE_NO = 20;
	/** 회원번호 */
	private static final int LEN_MEMBER_NO = 14;
	/** 기기명 */
	private static final int LEN_DEVICE_NM = 100;
	/** 운영체제 */
	private static final int LEN_OS_TYPE_CD = 2;
	/** 앱버전 */
	private static final int LEN_APP_VER = 10;
	/** 등록일자 */
	private static final int LEN_REGIST_DT = 8;
	/** 최종사용일자 */
	private static final int LEN_LAST_USE_DT = 8;
	/** 푸시수신여부 */
	private static final int LEN_PUSH_YN = 1;
	/** 생체인증여부 */
	private static final int LEN_BIO_YN = 1;
	/** 인증실패횟수 */
	private static final int LEN_FAIL_CNT = 3;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(MbDeviceVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getDeviceNo(), LEN_DEVICE_NO);
		rec.putText(vo.getMemberNo(), LEN_MEMBER_NO);
		rec.putText(vo.getDeviceNm(), LEN_DEVICE_NM);
		rec.putText(vo.getOsTypeCd(), LEN_OS_TYPE_CD);
		rec.putText(vo.getAppVer(), LEN_APP_VER);
		rec.putText(vo.getRegistDt(), LEN_REGIST_DT);
		rec.putText(vo.getLastUseDt(), LEN_LAST_USE_DT);
		rec.putText(vo.getPushYn(), LEN_PUSH_YN);
		rec.putText(vo.getBioYn(), LEN_BIO_YN);
		rec.putNumber(vo.getFailCnt(), LEN_FAIL_CNT);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public MbDeviceVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		MbDeviceVO vo = new MbDeviceVO();
		vo.setDeviceNo(rec.getText(LEN_DEVICE_NO));
		vo.setMemberNo(rec.getText(LEN_MEMBER_NO));
		vo.setDeviceNm(rec.getText(LEN_DEVICE_NM));
		vo.setOsTypeCd(rec.getText(LEN_OS_TYPE_CD));
		vo.setAppVer(rec.getText(LEN_APP_VER));
		vo.setRegistDt(rec.getText(LEN_REGIST_DT));
		vo.setLastUseDt(rec.getText(LEN_LAST_USE_DT));
		vo.setPushYn(rec.getText(LEN_PUSH_YN));
		vo.setBioYn(rec.getText(LEN_BIO_YN));
		vo.setFailCnt(rec.getNumber(LEN_FAIL_CNT));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<MbDeviceVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (MbDeviceVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<MbDeviceVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<MbDeviceVO> list = new ArrayList<MbDeviceVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				MbDeviceVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(MbDeviceVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<MbDeviceVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
