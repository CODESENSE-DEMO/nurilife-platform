package kr.co.nurilife.sfa.ld.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import kr.co.nurilife.common.flow.FlowRule;

/**
 * @Class Name : LdDbPurchaseFlow.java
 * @Description : DB구매 상태 전이 규칙
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.10     김성훈         최초생성
 * @ 2018.01.21     장혜린         CSR-2018-0350 성능 개선(인덱스 힌트 추가)
 * @ 2019.02.17     조은비         CSR-2019-0088 운영 오류 수정
 * @ 2022.11.05     서준호         CSR-2022-0472 불필요 로그 정리
 * @ 2024.09.04     박지영         CSR-2024-0622 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class LdDbPurchaseFlow {

	/** 등록 */
	public static final String ST_01 = "01";

	/** 배정 */
	public static final String ST_02 = "02";

	/** 진행 */
	public static final String ST_03 = "03";

	/** 완료 */
	public static final String ST_04 = "04";

	/** 보류 */
	public static final String ST_06 = "06";

	/** 종결 */
	public static final String ST_99 = "99";

	/** 최초 상태 */
	public static final String INIT = "01";

	public static final FlowRule RULE = new FlowRule()
			.state("01", "등록")
			.state("02", "배정")
			.state("03", "진행")
			.state("04", "완료")
			.state("06", "보류")
			.state("99", "종결")
			.action("assign", "02", "01", "06")
			.action("start", "03", "02")
			.action("hold", "06", "02", "03")
			.action("complete", "04", "03")
			.action("close", "99", "01", "04", "06");

	private static final Map<String, String> ACTION_NAMES = new LinkedHashMap<String, String>();
	static {
		ACTION_NAMES.put("assign", "배정");
		ACTION_NAMES.put("start", "진행시작");
		ACTION_NAMES.put("hold", "보류");
		ACTION_NAMES.put("complete", "완료");
		ACTION_NAMES.put("close", "종결");
	}

	private LdDbPurchaseFlow() {
	}

	/** 화면에서 내용을 고칠 수 있는 상태인지. 처리가 시작된 건은 정정이나 반려/보완으로만 바꾼다. */
	public static boolean isEditable(String statCd) {
		return Arrays.asList("01", "06").contains(statCd);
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
