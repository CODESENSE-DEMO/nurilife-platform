package kr.co.nurilife.sfa.core;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 가망고객 배정. 같은 지역 설계사 중 배정률(배정건/한도)이 가장 낮은 사람에게 주고, 없으면 다른 지역으로 넓힌다.
 */
public class LeadAssigner {

	/** 배정 대상 설계사 */
	public static class Agent {
		private final String agentCd;
		private final String regionCd;
		private final int capacity;
		private int assigned;

		public Agent(String agentCd, String regionCd, int capacity, int assigned) {
			this.agentCd = agentCd;
			this.regionCd = regionCd;
			this.capacity = capacity;
			this.assigned = assigned;
		}

		public int getAssigned() {
			return assigned;
		}
	}

	private final List<Agent> agents;

	public LeadAssigner(List<Agent> agents) {
		this.agents = new ArrayList<Agent>(agents);
	}

	/**
	 * @param leads 가망고객번호 -> 지역코드 (우선순위 순)
	 * @return 가망고객번호 -> 설계사코드. 남은 설계사가 없으면 값이 null
	 */
	public Map<String, String> assign(Map<String, String> leads) {
		Map<String, String> result = new LinkedHashMap<String, String>();
		for (Map.Entry<String, String> lead : leads.entrySet()) {
			Agent agent = pick(lead.getValue());
			if (agent == null) {
				agent = pick(null);
			}
			if (agent != null) {
				agent.assigned++;
			}
			result.put(lead.getKey(), agent == null ? null : agent.agentCd);
		}
		return result;
	}

	private Agent pick(String regionCd) {
		Agent best = null;
		for (Agent agent : agents) {
			if (agent.assigned >= agent.capacity || regionCd != null && !regionCd.equals(agent.regionCd)) {
				continue;
			}
			// 배정률 비교를 정수 곱으로 해서 소수 오차를 피한다. 같으면 목록 앞쪽이 우선
			if (best == null || (long) agent.assigned * best.capacity < (long) best.assigned * agent.capacity) {
				best = agent;
			}
		}
		return best;
	}
}
