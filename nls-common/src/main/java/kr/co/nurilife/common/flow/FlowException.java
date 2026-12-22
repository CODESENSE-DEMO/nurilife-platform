package kr.co.nurilife.common.flow;

/**
 * @Class Name : FlowException.java
 * @Description : 허용되지 않는 상태 전이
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
public class FlowException extends RuntimeException {

	private static final long serialVersionUID = 4418822076511094127L;

	public FlowException(String action, String stateName) {
		super("현재 상태(" + stateName + ")에서는 처리할 수 없습니다. 처리구분: " + action);
	}
}
