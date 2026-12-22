package kr.co.nurilife.dws.core;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

/** 스냅샷 비교. 행 = 키 -> (컬럼 -> 값) */
public class SnapshotDiff {

	private final Set<String> added = new TreeSet<String>();
	private final Set<String> removed = new TreeSet<String>();
	private final Map<String, Set<String>> changed = new LinkedHashMap<String, Set<String>>();

	public SnapshotDiff(Map<String, Map<String, String>> before, Map<String, Map<String, String>> after) {
		for (String key : new TreeSet<String>(before.keySet())) {
			if (!after.containsKey(key)) {
				removed.add(key);
				continue;
			}
			Set<String> columns = changedColumns(before.get(key), after.get(key));
			if (!columns.isEmpty()) {
				changed.put(key, columns);
			}
		}
		added.addAll(after.keySet());
		added.removeAll(before.keySet());
	}

	private static Set<String> changedColumns(Map<String, String> before, Map<String, String> after) {
		Set<String> columns = new TreeSet<String>(before.keySet());
		columns.addAll(after.keySet());
		Set<String> diff = new TreeSet<String>();
		for (String column : columns) {
			if (!Objects.equals(before.get(column), after.get(column))) {
				diff.add(column);
			}
		}
		return diff;
	}

	public Set<String> getAdded() {
		return Collections.unmodifiableSet(added);
	}

	public Set<String> getRemoved() {
		return Collections.unmodifiableSet(removed);
	}

	/** 바뀐 행 -> 바뀐 컬럼 */
	public Map<String, Set<String>> getChanged() {
		return Collections.unmodifiableMap(changed);
	}

	public boolean isSame() {
		return added.isEmpty() && removed.isEmpty() && changed.isEmpty();
	}
}
