package kr.co.nurilife.dws.kp.service;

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
 * @Class Name : KpKpiIfRecord.java
 * @Description : 핵심지표 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     서준호         최초생성
 * @ 2019.12.07     한승우         CSR-2019-0214 검색조건 기본값 변경
 * @ 2020.07.12     박지영         CSR-2020-0559 개인정보 마스킹 적용
 * @ 2023.09.11     조은비         CSR-2023-0573 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class KpKpiIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "DWSK014";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 586;

	private static final int LEN_GUBUN = 1;
	/** 지표번호 */
	private static final int LEN_KPI_NO = 14;
	/** 지표명 */
	private static final int LEN_KPI_NM = 100;
	/** 지표그룹 */
	private static final int LEN_KPI_GRP_CD = 2;
	/** 산식 */
	private static final int LEN_FORMULA_CN = 200;
	/** 단위 */
	private static final int LEN_UNIT_CD = 2;
	/** 목표값 */
	private static final int LEN_TARGET_VAL = 13;
	/** 실적값 */
	private static final int LEN_ACTUAL_VAL = 13;
	/** 가중치율 */
	private static final int LEN_WEIGHT_RATE = 10;
	/** 기준일자 */
	private static final int LEN_BASE_DT = 8;
	/** 상향지표여부 */
	private static final int LEN_HIGHER_BETTER_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(KpKpiVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getKpiNo(), LEN_KPI_NO);
		rec.putText(vo.getKpiNm(), LEN_KPI_NM);
		rec.putText(vo.getKpiGrpCd(), LEN_KPI_GRP_CD);
		rec.putText(vo.getFormulaCn(), LEN_FORMULA_CN);
		rec.putText(vo.getUnitCd(), LEN_UNIT_CD);
		rec.putNumber(vo.getTargetVal(), LEN_TARGET_VAL);
		rec.putNumber(vo.getActualVal(), LEN_ACTUAL_VAL);
		rec.putNumber(vo.getWeightRate(), LEN_WEIGHT_RATE);
		rec.putText(vo.getBaseDt(), LEN_BASE_DT);
		rec.putText(vo.getHigherBetterYn(), LEN_HIGHER_BETTER_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public KpKpiVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		KpKpiVO vo = new KpKpiVO();
		vo.setKpiNo(rec.getText(LEN_KPI_NO));
		vo.setKpiNm(rec.getText(LEN_KPI_NM));
		vo.setKpiGrpCd(rec.getText(LEN_KPI_GRP_CD));
		vo.setFormulaCn(rec.getText(LEN_FORMULA_CN));
		vo.setUnitCd(rec.getText(LEN_UNIT_CD));
		vo.setTargetVal(rec.getNumber(LEN_TARGET_VAL));
		vo.setActualVal(rec.getNumber(LEN_ACTUAL_VAL));
		vo.setWeightRate(rec.getNumber(LEN_WEIGHT_RATE));
		vo.setBaseDt(rec.getText(LEN_BASE_DT));
		vo.setHigherBetterYn(rec.getText(LEN_HIGHER_BETTER_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<KpKpiVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (KpKpiVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<KpKpiVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<KpKpiVO> list = new ArrayList<KpKpiVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				KpKpiVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(KpKpiVO vo) {
		totalCnt++;
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<KpKpiVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
