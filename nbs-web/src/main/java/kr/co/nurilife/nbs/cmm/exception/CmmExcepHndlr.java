package kr.co.nurilife.nbs.cmm.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import egovframework.rte.fdl.cmmn.exception.handler.ExceptionHandler;

/**
 * @Class Name : CmmExcepHndlr.java
 * @Description : 서비스 계층 예외 공통 로깅 핸들러
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     김성훈        최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2011.03.02
 * @version 1.0
 */
public class CmmExcepHndlr implements ExceptionHandler {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmmExcepHndlr.class);

	@Override
	public void occur(Exception ex, String packageName) {
		LOGGER.error(packageName, ex);
	}
}
