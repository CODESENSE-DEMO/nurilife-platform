package kr.co.nurilife.fis.core;

import java.math.BigDecimal;

/** 분개 한 줄 */
public class SlipLine {

	public static final String DEBIT = "D";
	public static final String CREDIT = "C";

	private final String acctCd;
	private final String orgCd;
	private final String drCr;
	private final BigDecimal amt;

	public SlipLine(String acctCd, String orgCd, String drCr, BigDecimal amt) {
		this.acctCd = acctCd;
		this.orgCd = orgCd;
		this.drCr = drCr;
		this.amt = amt;
	}

	/** 차변은 +, 대변은 - */
	public BigDecimal signedAmt() {
		return DEBIT.equals(drCr) ? amt : amt.negate();
	}

	public String getAcctCd() {
		return acctCd;
	}

	public String getOrgCd() {
		return orgCd;
	}

	public String getDrCr() {
		return drCr;
	}

	public BigDecimal getAmt() {
		return amt;
	}
}
