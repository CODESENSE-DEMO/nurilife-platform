package kr.co.nurilife.common.flow;

import java.util.Collections;
import java.util.List;

/**
 * @Class Name : BizRuleException.java
 * @Description : 업무 규칙 위반. 메시지는 화면에 그대로 보여준다
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     조은비        최초생성
 *
 * @author 누리생명 공통개발파트 (조은비)
 * @since 2015.07.06
 * @version 1.0
 */
public class BizRuleException extends RuntimeException {

	private static final long serialVersionUID = 7265100934460912285L;

	private final List<String> messages;

	public BizRuleException(String message) {
		this(Collections.singletonList(message));
	}

	public BizRuleException(List<String> messages) {
		super(String.join("\n", messages));
		this.messages = Collections.unmodifiableList(messages);
	}

	public List<String> getMessages() {
		return messages;
	}
}
