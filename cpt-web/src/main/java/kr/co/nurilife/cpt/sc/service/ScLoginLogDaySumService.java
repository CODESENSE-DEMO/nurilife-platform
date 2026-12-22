package kr.co.nurilife.cpt.sc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ScLoginLogDaySumService.java
 * @Description : 로그인기록 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     신미경         최초생성
 * @ 2019.05.24     서준호         CSR-2019-0471 개인정보 마스킹 적용
 * @ 2019.07.25     장혜린         CSR-2019-0785 상품 개정 반영
 * @ 2024.04.17     장혜린         CSR-2024-0514 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ScLoginLogDaySumService {

	/**
	 * 로그인기록 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScLoginLogDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registScLoginLogDaySum(ScLoginLogDaySumVO vo) throws Exception;

	/**
	 * 로그인기록 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScLoginLogDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyScLoginLogDaySum(ScLoginLogDaySumVO vo) throws Exception;

	/**
	 * 로그인기록 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScLoginLogDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removeScLoginLogDaySum(ScLoginLogDaySumVO vo) throws Exception;

	/**
	 * 로그인기록 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScLoginLogDaySumVO
	 * @return 조회한 로그인기록 일집계
	 * @exception Exception
	 */
	ScLoginLogDaySumVO retrieveScLoginLogDaySum(ScLoginLogDaySumVO vo) throws Exception;

	/**
	 * 로그인기록 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 일집계 목록
	 * @exception Exception
	 */
	List<?> retrieveScLoginLogDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 로그인기록 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 일집계 총 갯수
	 * @exception
	 */
	int retrieveScLoginLogDaySumListCnt(CmmDefaultVO searchVO);

}
