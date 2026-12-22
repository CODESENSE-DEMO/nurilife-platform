package kr.co.nurilife.dws.core;

import java.math.BigDecimal;
import java.util.List;

import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;

/** 계약 유지율. n 회차 유지율 = n 회차를 낸 계약 보험료 / 대상 계약 보험료 */
public final class Persistency {

	/** 유지율 계산에 필요한 계약 정보 */
	public static class Contract {
		private final String contractDt;
		private final String endDt;
		private final BigDecimal monthlyPrem;

		/** @param endDt 해지/실효일. 유지 중이면 null */
		public Contract(String contractDt, String endDt, BigDecimal monthlyPrem) {
			this.contractDt = contractDt;
			this.endDt = endDt;
			this.monthlyPrem = monthlyPrem;
		}
	}

	private Persistency() {
	}

	/**
	 * @param closeYm 마감년월
	 * @param round 회차 (13, 25, 37 ...). 마감월에 이 회차가 돌아온 계약만 대상이다.
	 * @return 유지율(%) 소수 둘째 자리. 대상이 없으면 0
	 */
	public static BigDecimal rate(List<Contract> contracts, String closeYm, int round) {
		String targetYm = DtUtil.addYm(closeYm, -(round - 1));
		BigDecimal base = BigDecimal.ZERO;
		BigDecimal kept = BigDecimal.ZERO;
		for (Contract c : contracts) {
			if (!c.contractDt.startsWith(targetYm)) {
				continue;
			}
			base = base.add(c.monthlyPrem);
			String roundDt = DtUtil.addMonths(c.contractDt, round - 1);
			if (c.endDt == null || c.endDt.compareTo(roundDt) >= 0) {
				kept = kept.add(c.monthlyPrem);
			}
		}
		return AmtUtil.percent(kept, base, 2);
	}
}
