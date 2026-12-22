package kr.co.nurilife.cpt.sc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ScLoginLogHistService.java
 * @Description : 로그인기록 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.20     황보람         최초생성
 * @ 2024.01.07     서준호         CSR-2024-0699 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ScLoginLogHistService {

	/**
	 * 로그인기록 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScLoginLogHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registScLoginLogHist(ScLoginLogHistVO vo) throws Exception;

	/**
	 * 로그인기록 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScLoginLogHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyScLoginLogHist(ScLoginLogHistVO vo) throws Exception;

	/**
	 * 로그인기록 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScLoginLogHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeScLoginLogHist(ScLoginLogHistVO vo) throws Exception;

	/**
	 * 로그인기록 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScLoginLogHistVO
	 * @return 조회한 로그인기록 변경이력
	 * @exception Exception
	 */
	ScLoginLogHistVO retrieveScLoginLogHist(ScLoginLogHistVO vo) throws Exception;

	/**
	 * 로그인기록 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveScLoginLogHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 로그인기록 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 변경이력 총 갯수
	 * @exception
	 */
	int retrieveScLoginLogHistListCnt(CmmDefaultVO searchVO);

}
