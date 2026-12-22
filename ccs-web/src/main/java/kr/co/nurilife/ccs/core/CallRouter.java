package kr.co.nurilife.ccs.core;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** 인입콜 분배 */
public class CallRouter {

	/** 우수고객은 이만큼 더 기다린 것으로 친다 (초) */
	static final int VIP_BONUS_SEC = 120;

	/** 이 시간을 넘게 기다리면 스킬이 달라도 연결한다 (초) */
	static final int OVERFLOW_SEC = 180;

	/** 대기 중인 콜 */
	public static class Call {
		private final String callId;
		private final String skillCd;
		private final boolean vip;
		private final long queuedAt;

		public Call(String callId, String skillCd, boolean vip, long queuedAt) {
			this.callId = callId;
			this.skillCd = skillCd;
			this.vip = vip;
			this.queuedAt = queuedAt;
		}

		private long score(long now) {
			return now - queuedAt + (vip ? VIP_BONUS_SEC : 0);
		}

		public String getCallId() {
			return callId;
		}
	}

	/** 대기 중인 상담원 */
	public static class Counselor {
		private final String counselorId;
		private final Set<String> skills;
		private final long idleSince;

		public Counselor(String counselorId, Collection<String> skills, long idleSince) {
			this.counselorId = counselorId;
			this.skills = new HashSet<String>(skills);
			this.idleSince = idleSince;
		}

		public String getCounselorId() {
			return counselorId;
		}
	}

	/** 연결 결과 */
	public static class Match {
		private final Call call;
		private final Counselor counselor;

		Match(Call call, Counselor counselor) {
			this.call = call;
			this.counselor = counselor;
		}

		public Call getCall() {
			return call;
		}

		public Counselor getCounselor() {
			return counselor;
		}
	}

	private final List<Call> calls = new ArrayList<Call>();
	private final List<Counselor> counselors = new ArrayList<Counselor>();

	public synchronized void enqueue(Call call) {
		calls.add(call);
	}

	public synchronized void ready(Counselor counselor) {
		counselors.add(counselor);
	}

	/** 다음에 연결할 한 쌍. 연결할 수 있는 조합이 없으면 null */
	public synchronized Match next(long now) {
		List<Call> waiting = new ArrayList<Call>(calls);
		waiting.sort((a, b) -> Long.compare(b.score(now), a.score(now)));
		for (Call call : waiting) {
			Counselor counselor = pick(call, now);
			if (counselor != null) {
				calls.remove(call);
				counselors.remove(counselor);
				return new Match(call, counselor);
			}
		}
		return null;
	}

	private Counselor pick(Call call, long now) {
		Counselor skilled = null;
		Counselor any = null;
		for (Counselor c : counselors) {
			if (any == null || c.idleSince < any.idleSince) {
				any = c;
			}
			if (c.skills.contains(call.skillCd) && (skilled == null || c.idleSince < skilled.idleSince)) {
				skilled = c;
			}
		}
		if (skilled != null) {
			return skilled;
		}
		return now - call.queuedAt > OVERFLOW_SEC ? any : null;
	}

	public synchronized int waitingCount() {
		return calls.size();
	}
}
