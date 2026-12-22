package kr.co.nurilife.sfa.pf.service;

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
 * @Class Name : PfClawbackIfRecord.java
 * @Description : 환수 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.08     강민호         최초생성
 * @ 2017.07.12     권혁진         CSR-2017-0789 차세대 전환 대응
 * @ 2018.02.19     강민호         CSR-2018-0045 운영 오류 수정
 * @ 2018.09.12     김성훈         CSR-2018-0309 화면 항목 변경
 * @ 2023.06.20     황보람         CSR-2023-0227 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class PfClawbackIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "SFAP012";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 359;

	private static final int LEN_GUBUN = 1;
	/** 환수번호 */
	private static final int LEN_CLAWBACK_NO = 14;
	/** 설계사코드 */
	private static final int LEN_AGENT_CD = 8;
	/** 설계사명 */
	private static final int LEN_AGENT_NM = 50;
	/** 계약번호 */
	private static final int LEN_CONT_NO = 14;
	/** 발생일자 */
	private static final int LEN_OCCUR_DT = 8;
	/** 환수사유 */
	private static final int LEN_REASON_CD = 2;
	/** 기지급수수료금액 */
	private static final int LEN_PAID_COMM_AMT = 12;
	/** 환수금액 */
	private static final int LEN_CLAWBACK_AMT = 12;
	/** 회수금액 */
	private static final int LEN_COLLECT_AMT = 12;
	/** 분할횟수 */
	private static final int LEN_INSTALL_CNT = 3;
	/** 보증보험청구여부 */
	private static final int LEN_GUARANTEE_USE_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(PfClawbackVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getClawbackNo(), LEN_CLAWBACK_NO);
		rec.putText(vo.getAgentCd(), LEN_AGENT_CD);
		rec.putText(vo.getAgentNm(), LEN_AGENT_NM);
		rec.putText(vo.getContNo(), LEN_CONT_NO);
		rec.putText(vo.getOccurDt(), LEN_OCCUR_DT);
		rec.putText(vo.getReasonCd(), LEN_REASON_CD);
		rec.putNumber(vo.getPaidCommAmt(), LEN_PAID_COMM_AMT);
		rec.putNumber(vo.getClawbackAmt(), LEN_CLAWBACK_AMT);
		rec.putNumber(vo.getCollectAmt(), LEN_COLLECT_AMT);
		rec.putNumber(vo.getInstallCnt(), LEN_INSTALL_CNT);
		rec.putText(vo.getGuaranteeUseYn(), LEN_GUARANTEE_USE_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public PfClawbackVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		PfClawbackVO vo = new PfClawbackVO();
		vo.setClawbackNo(rec.getText(LEN_CLAWBACK_NO));
		vo.setAgentCd(rec.getText(LEN_AGENT_CD));
		vo.setAgentNm(rec.getText(LEN_AGENT_NM));
		vo.setContNo(rec.getText(LEN_CONT_NO));
		vo.setOccurDt(rec.getText(LEN_OCCUR_DT));
		vo.setReasonCd(rec.getText(LEN_REASON_CD));
		vo.setPaidCommAmt(rec.getNumber(LEN_PAID_COMM_AMT));
		vo.setClawbackAmt(rec.getNumber(LEN_CLAWBACK_AMT));
		vo.setCollectAmt(rec.getNumber(LEN_COLLECT_AMT));
		vo.setInstallCnt(rec.getNumber(LEN_INSTALL_CNT));
		vo.setGuaranteeUseYn(rec.getText(LEN_GUARANTEE_USE_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<PfClawbackVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (PfClawbackVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<PfClawbackVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<PfClawbackVO> list = new ArrayList<PfClawbackVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				PfClawbackVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(PfClawbackVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getPaidCommAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<PfClawbackVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
