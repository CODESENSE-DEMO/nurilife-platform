package kr.co.nurilife.fis.gl.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import kr.co.nurilife.common.flow.FlowRule;

/**
 * @Class Name : GlClosingFlow.java
 * @Description : 결산작업 상태 전이 규칙
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.21     오지은         최초생성
 * @ 2016.03.04     황보람         CSR-2016-0487 상품 개정 반영
 * @ 2016.06.21     김성훈         CSR-2016-0584 불필요 로그 정리
 * @ 2017.12.06     한승우         CSR-2017-0157 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class GlClosingFlow {

	/** 작성 */
	public static final String ST_01 = "01";

	/** 승인요청 */
	public static final String ST_02 = "02";

	/** 승인 */
	public static final String ST_03 = "03";

	/** 전기완료 */
	public static final String ST_04 = "04";

	/** 반려 */
	public static final String ST_05 = "05";

	/** 취소 */
	public static final String ST_99 = "99";

	/** 최초 상태 */
	public static final String INIT = "01";

	public static final FlowRule RULE = new FlowRule()
			.state("01", "작성")
			.state("02", "승인요청")
			.state("03", "승인")
			.state("04", "전기완료")
			.state("05", "반려")
			.state("99", "취소")
			.action("requestAprv", "02", "01", "05")
			.action("approve", "03", "02")
			.action("reject", "05", "02")
			.action("post", "04", "03")
			.action("cancel", "99", "01", "02", "05");

	private static final Map<String, String> ACTION_NAMES = new LinkedHashMap<String, String>();
	static {
		ACTION_NAMES.put("requestAprv", "승인요청");
		ACTION_NAMES.put("approve", "승인");
		ACTION_NAMES.put("reject", "반려");
		ACTION_NAMES.put("post", "전기");
		ACTION_NAMES.put("cancel", "취소");
	}

	private GlClosingFlow() {
	}

	/** 화면에서 내용을 고칠 수 있는 상태인지. 처리가 시작된 건은 정정이나 반려/보완으로만 바꾼다. */
	public static boolean isEditable(String statCd) {
		return Arrays.asList("01", "05").contains(statCd);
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
