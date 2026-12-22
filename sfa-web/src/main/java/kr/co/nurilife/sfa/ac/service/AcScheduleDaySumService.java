package kr.co.nurilife.sfa.ac.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcScheduleDaySumService.java
 * @Description : 영업일정 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     장혜린         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface AcScheduleDaySumService {

	/**
	 * 영업일정 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcScheduleDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registAcScheduleDaySum(AcScheduleDaySumVO vo) throws Exception;

	/**
	 * 영업일정 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcScheduleDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyAcScheduleDaySum(AcScheduleDaySumVO vo) throws Exception;

	/**
	 * 영업일정 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcScheduleDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removeAcScheduleDaySum(AcScheduleDaySumVO vo) throws Exception;

	/**
	 * 영업일정 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcScheduleDaySumVO
	 * @return 조회한 영업일정 일집계
	 * @exception Exception
	 */
	AcScheduleDaySumVO retrieveAcScheduleDaySum(AcScheduleDaySumVO vo) throws Exception;

	/**
	 * 영업일정 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업일정 일집계 목록
	 * @exception Exception
	 */
	List<?> retrieveAcScheduleDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 영업일정 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업일정 일집계 총 갯수
	 * @exception
	 */
	int retrieveAcScheduleDaySumListCnt(CmmDefaultVO searchVO);

}
