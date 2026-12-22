package kr.co.nurilife.cpt.rq.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import kr.co.nurilife.common.flow.FlowRule;

/**
 * @Class Name : RqInquiryFlow.java
 * @Description : 온라인문의 상태 전이 규칙
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     조은비         최초생성
 * @ 2020.02.03     장혜린         CSR-2020-0768 성능 개선(인덱스 힌트 추가)
 * @ 2023.11.01     윤태식         CSR-2023-0838 금감원 지적사항 반영
 * @ 2024.03.03     한승우         CSR-2024-0173 금감원 지적사항 반영
 * @ 2024.07.08     임재현         CSR-2024-0601 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public final class RqInquiryFlow {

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

	private RqInquiryFlow() {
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
