package kr.co.nurilife.ccs.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;

import org.junit.Test;

public class CcsCoreTest {

	private final SlaClock clock = new SlaClock(Collections.singleton("20240506"));

	@Test
	public void 금요일_저녁_접수는_휴일을_건너뛴다() {
		// 05.03(금) 17:00 접수, 2시간 -> 1시간은 금요일, 나머지는 주말과 05.06(대체휴일) 뒤인 화요일
		assertEquals(LocalDateTime.of(2024, 5, 7, 10, 0), clock.dueAt(LocalDateTime.of(2024, 5, 3, 17, 0), 120));
		assertEquals(LocalDateTime.of(2024, 5, 7, 9, 30), clock.dueAt(LocalDateTime.of(2024, 5, 3, 18, 0), 30));
	}

	@Test
	public void 업무시간만_센다() {
		assertEquals(120, clock.workMinutes(LocalDateTime.of(2024, 5, 3, 17, 0), LocalDateTime.of(2024, 5, 7, 10, 0)));
		assertEquals(0, clock.workMinutes(LocalDateTime.of(2024, 5, 4, 9, 0), LocalDateTime.of(2024, 5, 6, 18, 0)));
		assertFalse(clock.isOverdue(LocalDateTime.of(2024, 5, 3, 17, 0), 120, LocalDateTime.of(2024, 5, 7, 10, 0)));
		assertTrue(clock.isOverdue(LocalDateTime.of(2024, 5, 3, 17, 0), 120, LocalDateTime.of(2024, 5, 7, 10, 1)));
	}

	@Test
	public void 우수고객이_먼저_연결된다() {
		CallRouter router = new CallRouter();
		router.enqueue(new CallRouter.Call("C1", "CLAIM", false, 0));
		router.enqueue(new CallRouter.Call("C2", "CLAIM", true, 60));
		router.ready(new CallRouter.Counselor("U1", Arrays.asList("CLAIM"), 50));
		router.ready(new CallRouter.Counselor("U2", Arrays.asList("CLAIM"), 10));
		CallRouter.Match match = router.next(100);
		assertEquals("C2", match.getCall().getCallId());
		assertEquals("U2", match.getCounselor().getCounselorId());
		assertEquals(1, router.waitingCount());
	}

	@Test
	public void 스킬이_달라도_오래_기다리면_연결한다() {
		CallRouter router = new CallRouter();
		router.enqueue(new CallRouter.Call("C1", "LOAN", false, 0));
		router.ready(new CallRouter.Counselor("U1", Arrays.asList("CLAIM"), 0));
		assertNull(router.next(CallRouter.OVERFLOW_SEC));
		assertEquals("U1", router.next(CallRouter.OVERFLOW_SEC + 1).getCounselor().getCounselorId());
	}
}
