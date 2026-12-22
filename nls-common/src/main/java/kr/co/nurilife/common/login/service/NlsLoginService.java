package kr.co.nurilife.common.login.service;

import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : NlsLoginService.java
 * @Description : 공통 로그인 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     김성훈        최초생성
 *
 * @author 누리생명 공통개발파트 (김성훈)
 * @since 2012.04.09
 * @version 1.0
 */
public interface NlsLoginService {

	/**
	 * 아이디/비밀번호를 확인한다. 5회 연속 틀리면 잠긴다.
	 * @return 로그인 사용자. 실패하면 null
	 */
	LoginVO login(String userId, String password, String ip) throws Exception;
}
