package kr.co.nurilife.common.login.service.impl;

import java.util.Map;

import kr.co.nurilife.common.vo.LoginVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : NlsLoginMapper.java
 * @Description : 공통 로그인 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     오지은        최초생성
 *
 * @author 누리생명 공통개발파트 (오지은)
 * @since 2018.03.05
 * @version 1.0
 */
@Mapper("nlsLoginMapper")
public interface NlsLoginMapper {

	/** 사용자 조회 (password 에는 저장된 해시가 담긴다) */
	LoginVO selectUser(String userId) throws Exception;

	/** 연속 실패횟수 (잠금 판단용) */
	Integer selectFailCnt(String userId) throws Exception;

	void updateLoginFail(String userId) throws Exception;

	void updateLoginSuccess(Map<String, String> param) throws Exception;
}
