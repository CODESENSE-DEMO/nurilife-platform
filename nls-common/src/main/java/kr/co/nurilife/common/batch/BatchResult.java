package kr.co.nurilife.common.batch;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @Class Name : BatchResult.java
 * @Description : 배치 실행 결과 집계
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.09     권혁진        최초생성
 *
 * @author 누리생명 공통개발파트 (권혁진)
 * @since 2017.01.09
 * @version 1.0
 */
public class BatchResult {

	private static final int MAX_MESSAGES = 100;

	private final String jobId;
	private final long startedAt = System.currentTimeMillis();
	private int readCnt;
	private int successCnt;
	private int failCnt;
	private final List<String> messages = new ArrayList<String>();

	public BatchResult(String jobId) {
		this.jobId = jobId;
	}

	public void success() {
		readCnt++;
		successCnt++;
	}

	public void success(int count) {
		readCnt += count;
		successCnt += count;
	}

	public void fail(String key, String reason) {
		readCnt++;
		failCnt++;
		if (messages.size() < MAX_MESSAGES) {
			messages.add(key + " : " + reason);
		}
	}

	public String getJobId() {
		return jobId;
	}

	public int getReadCnt() {
		return readCnt;
	}

	public int getSuccessCnt() {
		return successCnt;
	}

	public int getFailCnt() {
		return failCnt;
	}

	public List<String> getMessages() {
		return Collections.unmodifiableList(messages);
	}

	@Override
	public String toString() {
		return "[" + jobId + "] 처리 " + readCnt + "건, 성공 " + successCnt + "건, 실패 " + failCnt + "건, "
				+ (System.currentTimeMillis() - startedAt) + "ms";
	}
}
