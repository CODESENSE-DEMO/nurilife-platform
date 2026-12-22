package kr.co.nurilife.ccs.vc.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import kr.co.nurilife.common.flow.FlowRule;

/**
 * @Class Name : VcDisputeFlow.java
 * @Description : 분쟁조정 상태 전이 규칙
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     이정민         최초생성
 * @ 2014.11.16     권혁진         CSR-2014-0092 신규 상품 대응
 * @ 2017.01.28     한승우         CSR-2017-0715 검색조건 기본값 변경
 * @ 2022.11.18     윤태식         CSR-2022-0321 불필요 로그 정리
 * @ 2024.09.14     황보람         CSR-2024-0146 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class VcDisputeFlow {

	/** 접수 */
	public static final String ST_01 = "01";

	/** 배정 */
	public static final String ST_02 = "02";

	/** 처리중 */
	public static final String ST_03 = "03";

	/** 처리완료 */
	public static final String ST_04 = "04";

	/** 이관 */
	public static final String ST_07 = "07";

	/** 종결 */
	public static final String ST_99 = "99";

	/** 최초 상태 */
	public static final String INIT = "01";

	public static final FlowRule RULE = new FlowRule()
			.state("01", "접수")
			.state("02", "배정")
			.state("03", "처리중")
			.state("04", "처리완료")
			.state("07", "이관")
			.state("99", "종결")
			.action("allocate", "02", "01", "07")
			.action("begin", "03", "02")
			.action("transfer", "07", "02", "03")
			.action("finish", "04", "03")
			.action("terminate", "99", "04");

	private static final Map<String, String> ACTION_NAMES = new LinkedHashMap<String, String>();
	static {
		ACTION_NAMES.put("allocate", "상담원배정");
		ACTION_NAMES.put("begin", "처리시작");
		ACTION_NAMES.put("transfer", "이관");
		ACTION_NAMES.put("finish", "처리완료");
		ACTION_NAMES.put("terminate", "종결");
	}

	private VcDisputeFlow() {
	}

	/** 화면에서 내용을 고칠 수 있는 상태인지. 처리가 시작된 건은 정정이나 반려/보완으로만 바꾼다. */
	public static boolean isEditable(String statCd) {
		return Arrays.asList("01", "07").contains(statCd);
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
