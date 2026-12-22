package kr.co.nurilife.cpt.my.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MySimulationDaySumService.java
 * @Description : 해약환급금조회 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     김성훈         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MySimulationDaySumService {

	/**
	 * 해약환급금조회 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MySimulationDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMySimulationDaySum(MySimulationDaySumVO vo) throws Exception;

	/**
	 * 해약환급금조회 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MySimulationDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMySimulationDaySum(MySimulationDaySumVO vo) throws Exception;

	/**
	 * 해약환급금조회 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MySimulationDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMySimulationDaySum(MySimulationDaySumVO vo) throws Exception;

	/**
	 * 해약환급금조회 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MySimulationDaySumVO
	 * @return 조회한 해약환급금조회 일집계
	 * @exception Exception
	 */
	MySimulationDaySumVO retrieveMySimulationDaySum(MySimulationDaySumVO vo) throws Exception;

	/**
	 * 해약환급금조회 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 일집계 목록
	 * @exception Exception
	 */
	List<?> retrieveMySimulationDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 해약환급금조회 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 일집계 총 갯수
	 * @exception
	 */
	int retrieveMySimulationDaySumListCnt(CmmDefaultVO searchVO);

}
