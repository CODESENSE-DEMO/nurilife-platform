package kr.co.nurilife.ccs.core;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import kr.co.nurilife.common.util.DtUtil;

/** 업무시간 기준 시계. 업무시간 밖에 접수되면 다음 업무 시작시각부터 센다. */
public class SlaClock {

	private static final LocalTime OPEN = LocalTime.of(9, 0);
	private static final LocalTime CLOSE = LocalTime.of(18, 0);

	private final Set<String> holidays;

	public SlaClock(Collection<String> holidays) {
		this.holidays = new HashSet<String>(holidays);
	}

	/** 접수시각부터 업무시간으로 minutes 분이 지난 시각 */
	public LocalDateTime dueAt(LocalDateTime receivedAt, long minutes) {
		LocalDateTime cursor = toWorkTime(receivedAt);
		long left = minutes;
		while (true) {
			long today = ChronoUnit.MINUTES.between(cursor, cursor.toLocalDate().atTime(CLOSE));
			if (left <= today) {
				return cursor.plusMinutes(left);
			}
			left -= today;
			cursor = toWorkTime(cursor.toLocalDate().plusDays(1).atTime(OPEN));
		}
	}

	/** 두 시각 사이의 업무시간(분) */
	public long workMinutes(LocalDateTime from, LocalDateTime to) {
		long total = 0;
		for (LocalDate day = from.toLocalDate(); !day.isAfter(to.toLocalDate()); day = day.plusDays(1)) {
			if (!DtUtil.isBusinessDay(day, holidays)) {
				continue;
			}
			LocalDateTime start = from.isAfter(day.atTime(OPEN)) ? from : day.atTime(OPEN);
			LocalDateTime end = to.isBefore(day.atTime(CLOSE)) ? to : day.atTime(CLOSE);
			if (start.isBefore(end)) {
				total += ChronoUnit.MINUTES.between(start, end);
			}
		}
		return total;
	}

	public boolean isOverdue(LocalDateTime receivedAt, long slaMinutes, LocalDateTime now) {
		return now.isAfter(dueAt(receivedAt, slaMinutes));
	}

	private LocalDateTime toWorkTime(LocalDateTime at) {
		LocalDateTime cursor = at;
		if (!cursor.toLocalTime().isBefore(CLOSE)) {
			cursor = cursor.toLocalDate().plusDays(1).atTime(OPEN);
		} else if (cursor.toLocalTime().isBefore(OPEN)) {
			cursor = cursor.toLocalDate().atTime(OPEN);
		}
		while (!DtUtil.isBusinessDay(cursor.toLocalDate(), holidays)) {
			cursor = cursor.toLocalDate().plusDays(1).atTime(OPEN);
		}
		return cursor;
	}
}
