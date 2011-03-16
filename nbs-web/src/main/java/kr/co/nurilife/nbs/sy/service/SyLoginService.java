package kr.co.nurilife.nbs.sy.service;

import kr.co.nurilife.nbs.cmm.service.LoginVO;

/**
 * @Class Name : SyLoginService.java
 * @Description : 로그인 처리 Service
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
public interface SyLoginService {

	/**
	 * 아이디/비밀번호로 로그인한다. 실패하면 null.
	 */
	LoginVO actionLogin(LoginVO vo) throws Exception;

	/**
	 * 로그아웃 시각을 기록한다.
	 */
	void updateLogout(LoginVO vo) throws Exception;
}
