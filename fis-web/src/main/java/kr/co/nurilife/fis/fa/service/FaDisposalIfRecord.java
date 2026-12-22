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
 * @Class Name : FaDisposalIfRecord.java
 * @Description : 자산처분 연계파일 레코드 (고정길이, MS949)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     이정민         최초생성
 * @ 2019.05.04     김성훈         CSR-2019-0835 컬럼 추가에 따른 수정
 * @ 2022.11.10     이정민         CSR-2022-0669 운영 오류 수정
 * @ 2023.02.07     김성훈         CSR-2023-0397 예외처리 보완
 * @ 2023.08.05     임재현         CSR-2023-0216 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class FaDisposalIfRecord {

	/** 파일 식별자 */
	public static final String FILE_ID = "FISF011";

	/** 데이터부 길이 (MS949 바이트) */
	public static final int LENGTH = 408;

	private static final int LEN_GUBUN = 1;
	/** 처분번호 */
	private static final int LEN_DISPOSAL_NO = 14;
	/** 자산번호 */
	private static final int LEN_ASSET_NO = 14;
	/** 처분일자 */
	private static final int LEN_DISPOSAL_DT = 8;
	/** 처분유형 */
	private static final int LEN_DISPOSAL_TYPE_CD = 2;
	/** 장부금액 */
	private static final int LEN_BOOK_AMT = 15;
	/** 매각금액 */
	private static final int LEN_SALE_AMT = 15;
	/** 처분손익금액 */
	private static final int LEN_GAIN_LOSS_AMT = 16;
	/** 매수자명 */
	private static final int LEN_BUYER_NM = 100;
	/** 세금계산서여부 */
	private static final int LEN_TAX_INVOICE_YN = 1;
	/** 상태 */
	private static final int LEN_STAT_CD = 2;
	/** 처리자 */
	private static final int LEN_PROC_USER_ID = 20;
	/** 비고 */
	private static final int LEN_RMK_CN = 200;

	private int totalCnt;
	private BigDecimal totalAmt = BigDecimal.ZERO;

	/** VO -> 데이터부 레코드 */
	public byte[] format(FaDisposalVO vo) {
		FixedRecord rec = new FixedRecord(LENGTH);
		rec.putText("D", LEN_GUBUN);
		rec.putText(vo.getDisposalNo(), LEN_DISPOSAL_NO);
		rec.putText(vo.getAssetNo(), LEN_ASSET_NO);
		rec.putText(vo.getDisposalDt(), LEN_DISPOSAL_DT);
		rec.putText(vo.getDisposalTypeCd(), LEN_DISPOSAL_TYPE_CD);
		rec.putNumber(vo.getBookAmt(), LEN_BOOK_AMT);
		rec.putNumber(vo.getSaleAmt(), LEN_SALE_AMT);
		rec.putNumber(vo.getGainLossAmt(), LEN_GAIN_LOSS_AMT);
		rec.putText(vo.getBuyerNm(), LEN_BUYER_NM);
		rec.putText(vo.getTaxInvoiceYn(), LEN_TAX_INVOICE_YN);
		rec.putText(vo.getStatCd(), LEN_STAT_CD);
		rec.putText(vo.getProcUserId(), LEN_PROC_USER_ID);
		rec.putText(vo.getRmkCn(), LEN_RMK_CN);
		return rec.toBytes();
	}

	/** 데이터부 레코드 -> VO */
	public FaDisposalVO parse(byte[] record) {
		FixedRecord rec = new FixedRecord(record, LENGTH);
		if (!"D".equals(rec.getText(LEN_GUBUN))) {
			throw new IllegalArgumentException("데이터부 레코드가 아닙니다.");
		}
		FaDisposalVO vo = new FaDisposalVO();
		vo.setDisposalNo(rec.getText(LEN_DISPOSAL_NO));
		vo.setAssetNo(rec.getText(LEN_ASSET_NO));
		vo.setDisposalDt(rec.getText(LEN_DISPOSAL_DT));
		vo.setDisposalTypeCd(rec.getText(LEN_DISPOSAL_TYPE_CD));
		vo.setBookAmt(rec.getNumber(LEN_BOOK_AMT));
		vo.setSaleAmt(rec.getNumber(LEN_SALE_AMT));
		vo.setGainLossAmt(rec.getNumber(LEN_GAIN_LOSS_AMT));
		vo.setBuyerNm(rec.getText(LEN_BUYER_NM));
		vo.setTaxInvoiceYn(rec.getText(LEN_TAX_INVOICE_YN));
		vo.setStatCd(rec.getText(LEN_STAT_CD));
		vo.setProcUserId(rec.getText(LEN_PROC_USER_ID));
		vo.setRmkCn(rec.getText(LEN_RMK_CN));
		return vo;
	}

	/** 헤더(H) + 데이터(D) + 트레일러(T) 파일을 쓴다. 줄 구분은 LF. */
	public void write(List<FaDisposalVO> list, String baseDt, OutputStream out) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		out.write(new FixedRecord(LENGTH).putText("H", LEN_GUBUN).putText(FILE_ID, 10).putText(baseDt, 8).toBytes());
		out.write('\n');
		for (FaDisposalVO vo : list) {
			out.write(format(vo));
			out.write('\n');
			accumulate(vo);
		}
		out.write(new FixedRecord(LENGTH).putText("T", LEN_GUBUN).putNumber(String.valueOf(totalCnt), 9)
				.putNumber(totalAmt.toPlainString(), 20).toBytes());
		out.write('\n');
	}

	/** 파일을 읽어 트레일러의 건수/금액과 맞는지 확인한 뒤 목록을 돌려준다. */
	public List<FaDisposalVO> read(InputStream in) throws IOException {
		totalCnt = 0;
		totalAmt = BigDecimal.ZERO;
		List<FaDisposalVO> list = new ArrayList<FaDisposalVO>();
		boolean trailer = false;
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, ValidUtil.MS949));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.startsWith("H")) {
				if (!line.substring(1, 11).trim().equals(FILE_ID)) {
					throw new IOException("다른 업무의 파일입니다. " + line.substring(1, 11).trim());
				}
			} else if (line.startsWith("D")) {
				FaDisposalVO vo = parse(line.getBytes(ValidUtil.MS949));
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

	private void accumulate(FaDisposalVO vo) {
		totalCnt++;
		totalAmt = totalAmt.add(AmtUtil.toDec(vo.getBookAmt()));
	}

	public int getTotalCnt() {
		return totalCnt;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	/** 메모리에서 한 번에 만드는 간편 메서드 */
	public byte[] toFile(List<FaDisposalVO> list, String baseDt) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		write(list, baseDt, out);
		return out.toByteArray();
	}
}
