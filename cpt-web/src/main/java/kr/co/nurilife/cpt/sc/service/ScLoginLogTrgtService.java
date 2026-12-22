package kr.co.nurilife.cpt.sc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ScLoginLogTrgtService.java
 * @Description : 로그인기록 처리대상 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     이정민         최초생성
 * @ 2019.02.06     장혜린         CSR-2019-0077 개인정보 마스킹 적용
 * @ 2022.03.08     황보람         CSR-2022-0566 개인정보 마스킹 적용
 * @ 2022.05.27     최동욱         CSR-2022-0842 불필요 로그 정리
 * @ 2023.01.22     오지은         CSR-2023-0040 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ScLoginLogTrgtService {

	/**
	 * 로그인기록 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScLoginLogTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registScLoginLogTrgt(ScLoginLogTrgtVO vo) throws Exception;

	/**
	 * 로그인기록 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScLoginLogTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyScLoginLogTrgt(ScLoginLogTrgtVO vo) throws Exception;

	/**
	 * 로그인기록 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScLoginLogTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void removeScLoginLogTrgt(ScLoginLogTrgtVO vo) throws Exception;

	/**
	 * 로그인기록 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScLoginLogTrgtVO
	 * @return 조회한 로그인기록 처리대상
	 * @exception Exception
	 */
	ScLoginLogTrgtVO retrieveScLoginLogTrgt(ScLoginLogTrgtVO vo) throws Exception;

	/**
	 * 로그인기록 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 처리대상 목록
	 * @exception Exception
	 */
	List<?> retrieveScLoginLogTrgtList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 로그인기록 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 처리대상 총 갯수
	 * @exception
	 */
	int retrieveScLoginLogTrgtListCnt(CmmDefaultVO searchVO);

}
