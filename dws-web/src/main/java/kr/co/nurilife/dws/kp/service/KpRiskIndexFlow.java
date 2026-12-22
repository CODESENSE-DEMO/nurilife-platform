package kr.co.nurilife.dws.kp.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import kr.co.nurilife.common.flow.FlowRule;

/**
 * @Class Name : KpRiskIndexFlow.java
 * @Description : 리스크지표 상태 전이 규칙
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     강민호         최초생성
 * @ 2018.06.25     강민호         CSR-2018-0713 차세대 전환 대응
 * @ 2018.12.26     최동욱         CSR-2018-0893 페이징 오류 수정
 * @ 2021.02.23     조은비         CSR-2021-0615 개인정보 마스킹 적용
 * @ 2024.10.16     황보람         CSR-2024-0407 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class KpRiskIndexFlow {

	/** 대기 */
	public static final String ST_01 = "01";

	/** 추출 */
	public static final String ST_02 = "02";

	/** 정제 */
	public static final String ST_03 = "03";

	/** 적재 */
	public static final String ST_04 = "04";

	/** 검증완료 */
	public static final String ST_05 = "05";

	/** 오류 */
	public static final String ST_09 = "09";

	/** 최초 상태 */
	public static final String INIT = "01";

	public static final FlowRule RULE = new FlowRule()
			.state("01", "대기")
			.state("02", "추출")
			.state("03", "정제")
			.state("04", "적재")
			.state("05", "검증완료")
			.state("09", "오류")
			.action("extract", "02", "01", "09")
			.action("cleanse", "03", "02")
			.action("load", "04", "03")
			.action("verify", "05", "04")
			.action("fail", "09", "01", "02", "03", "04");

	private static final Map<String, String> ACTION_NAMES = new LinkedHashMap<String, String>();
	static {
		ACTION_NAMES.put("extract", "추출");
		ACTION_NAMES.put("cleanse", "정제");
		ACTION_NAMES.put("load", "적재");
		ACTION_NAMES.put("verify", "검증");
		ACTION_NAMES.put("fail", "오류처리");
	}

	private KpRiskIndexFlow() {
	}

	/** 화면에서 내용을 고칠 수 있는 상태인지. 처리가 시작된 건은 정정이나 반려/보완으로만 바꾼다. */
	public static boolean isEditable(String statCd) {
		return Arrays.asList("01", "09").contains(statCd);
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
