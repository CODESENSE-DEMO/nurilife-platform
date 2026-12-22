package kr.co.nurilife.common.flow;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * @Class Name : FlowRule.java
 * @Description : 업무 상태 전이 규칙. 시스템별 XxxFlow 클래스가 자기 규칙을 등록해 쓴다
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     강민호        최초생성
 *
 * @author 누리생명 공통개발파트 (강민호)
 * @since 2013.09.02
 * @version 1.0
 */
public class FlowRule {

	private final Map<String, String> stateNames = new LinkedHashMap<String, String>();
	private final Map<String, List<String>> fromStates = new LinkedHashMap<String, List<String>>();
	private final Map<String, String> toState = new LinkedHashMap<String, String>();

	public FlowRule state(String code, String name) {
		stateNames.put(code, name);
		return this;
	}

	public FlowRule action(String action, String to, String... from) {
		toState.put(action, to);
		fromStates.put(action, Arrays.asList(from));
		return this;
	}

	public boolean canApply(String action, String state) {
		List<String> from = fromStates.get(action);
		return from != null && from.contains(state);
	}

	/** 이후 상태를 돌려준다. 허용되지 않는 전이면 FlowException */
	public String next(String action, String state) {
		if (!canApply(action, state)) {
			throw new FlowException(action, stateName(state));
		}
		return toState.get(action);
	}

	public String stateName(String code) {
		String name = stateNames.get(code);
		return name == null ? "알수없음(" + code + ")" : name;
	}

	public Map<String, String> getStateNames() {
		return Collections.unmodifiableMap(stateNames);
	}

	/** 더 이상 갈 곳이 없는 상태인지 */
	public boolean isFinal(String state) {
		for (List<String> from : fromStates.values()) {
			if (from.contains(state)) {
				return false;
			}
		}
		return true;
	}
}
