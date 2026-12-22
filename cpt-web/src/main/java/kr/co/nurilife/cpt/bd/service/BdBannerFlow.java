package kr.co.nurilife.cpt.bd.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import kr.co.nurilife.common.flow.FlowRule;

/**
 * @Class Name : BdBannerFlow.java
 * @Description : 배너 상태 전이 규칙
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.04     최동욱         최초생성
 * @ 2019.10.23     신미경         CSR-2019-0764 운영 오류 수정
 * @ 2020.02.17     황보람         CSR-2020-0473 상품 개정 반영
 * @ 2021.02.14     윤태식         CSR-2021-0192 금감원 지적사항 반영
 * @ 2022.03.22     박지영         CSR-2022-0589 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class BdBannerFlow {

	/** 신청 */
	public static final String ST_01 = "01";

	/** 본인확인 */
	public static final String ST_02 = "02";

	/** 접수 */
	public static final String ST_03 = "03";

	/** 처리완료 */
	public static final String ST_04 = "04";

	/** 보완요청 */
	public static final String ST_08 = "08";

	/** 신청취소 */
	public static final String ST_99 = "99";

	/** 최초 상태 */
	public static final String INIT = "01";

	public static final FlowRule RULE = new FlowRule()
			.state("01", "신청")
			.state("02", "본인확인")
			.state("03", "접수")
			.state("04", "처리완료")
			.state("08", "보완요청")
			.state("99", "신청취소")
			.action("verify", "02", "01")
			.action("receive", "03", "02", "08")
			.action("supplement", "08", "03")
			.action("complete", "04", "03")
			.action("withdraw", "99", "01", "02", "03", "08");

	private static final Map<String, String> ACTION_NAMES = new LinkedHashMap<String, String>();
	static {
		ACTION_NAMES.put("verify", "본인확인");
		ACTION_NAMES.put("receive", "접수");
		ACTION_NAMES.put("supplement", "보완요청");
		ACTION_NAMES.put("complete", "처리완료");
		ACTION_NAMES.put("withdraw", "신청취소");
	}

	private BdBannerFlow() {
	}

	/** 화면에서 내용을 고칠 수 있는 상태인지. 처리가 시작된 건은 정정이나 반려/보완으로만 바꾼다. */
	public static boolean isEditable(String statCd) {
		return Arrays.asList("01", "08").contains(statCd);
	}

	/** 처리구분 한글명 */
	public static String actionName(String action) {
		String name = ACTION_NAMES.get(action);
		return name == null ? action : name;
	}

	/** 이력/통지에 남기는 처리구분 코드 (등록 순번 2자리) */
	public static String actionCode(String action) {
		return String.format("%02d", new ArrayList<String>(ACTION_NAMES.keySet()).indexOf(action) + 1);
	}

	/** 현재 상태에서 누를 수 있는 처리 (처리구분 -> 한글명) */
	public static Map<String, String> actionsOf(String statCd) {
		Map<String, String> actions = new LinkedHashMap<String, String>();
		for (Map.Entry<String, String> e : ACTION_NAMES.entrySet()) {
			if (RULE.canApply(e.getKey(), statCd)) {
				actions.put(e.getKey(), e.getValue());
			}
		}
		return actions;
	}

	/** 아직 끝나지 않은 상태 목록 */
	public static List<String> openStates() {
		List<String> open = new ArrayList<String>();
		for (String state : RULE.getStateNames().keySet()) {
			if (!RULE.isFinal(state)) {
				open.add(state);
			}
		}
		return open;
	}
}
