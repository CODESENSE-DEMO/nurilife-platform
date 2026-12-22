package kr.co.nurilife.cpt.my.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MySimulationService.java
 * @Description : 해약환급금조회 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.12     강민호         최초생성
 * @ 2019.07.18     김성훈         CSR-2019-0335 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MySimulationService {

	/**
	 * 해약환급금조회을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MySimulationVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMySimulation(MySimulationVO vo) throws Exception;

	/**
	 * 해약환급금조회을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MySimulationVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMySimulation(MySimulationVO vo) throws Exception;

	/**
	 * 해약환급금조회을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MySimulationVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMySimulation(MySimulationVO vo) throws Exception;

	/**
	 * 해약환급금조회을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MySimulationVO
	 * @return 조회한 해약환급금조회
	 * @exception Exception
	 */
	MySimulationVO retrieveMySimulation(MySimulationVO vo) throws Exception;

	/**
	 * 해약환급금조회 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 목록
	 * @exception Exception
	 */
	List<?> retrieveMySimulationList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 해약환급금조회 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 총 갯수
	 * @exception
	 */
	int retrieveMySimulationListCnt(CmmDefaultVO searchVO);

}
