package kr.co.nurilife.fis.core;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** 분개 대차 검증 */
public final class SlipBalance {

	private SlipBalance() {
	}

	/** 오류 메시지 목록. 정상이면 빈 목록 */
	public static List<String> check(List<SlipLine> lines) {
		List<String> errors = new ArrayList<String>();
		if (lines.size() < 2) {
			errors.add("분개는 두 줄 이상이어야 합니다.");
		}
		BigDecimal gap = BigDecimal.ZERO;
		for (int i = 0; i < lines.size(); i++) {
			SlipLine line = lines.get(i);
			if (!SlipLine.DEBIT.equals(line.getDrCr()) && !SlipLine.CREDIT.equals(line.getDrCr())) {
				errors.add((i + 1) + "번째 줄의 차대구분이 올바르지 않습니다.");
			}
			if (line.getAmt().signum() <= 0) {
				errors.add((i + 1) + "번째 줄의 금액은 0보다 커야 합니다.");
			}
			gap = gap.add(line.signedAmt());
		}
		if (gap.signum() != 0) {
			errors.add("차변과 대변이 " + gap.abs().toPlainString() + "원 다릅니다.");
		}
		return errors;
	}

	/** 조직별 차변 - 대변. 차액이 없는 조직은 빠진다. */
	public static Map<String, BigDecimal> orgGap(List<SlipLine> lines) {
		Map<String, BigDecimal> gap = new TreeMap<String, BigDecimal>();
		for (SlipLine line : lines) {
			BigDecimal before = gap.get(line.getOrgCd());
			gap.put(line.getOrgCd(), before == null ? line.signedAmt() : before.add(line.signedAmt()));
		}
		for (String orgCd : new ArrayList<String>(gap.keySet())) {
			if (gap.get(orgCd).signum() == 0) {
				gap.remove(orgCd);
			}
		}
		return gap;
	}

	/** 전체는 맞지만 조직별로 안 맞는 전표에 본지점 계정 줄을 붙여 조직별로도 맞춘다. */
	public static List<SlipLine> settleInterOrg(List<SlipLine> lines, String interOrgAcctCd) {
		List<SlipLine> settled = new ArrayList<SlipLine>(lines);
		for (Map.Entry<String, BigDecimal> e : orgGap(lines).entrySet()) {
			String side = e.getValue().signum() > 0 ? SlipLine.CREDIT : SlipLine.DEBIT;
			settled.add(new SlipLine(interOrgAcctCd, e.getKey(), side, e.getValue().abs()));
		}
		return settled;
	}
}
