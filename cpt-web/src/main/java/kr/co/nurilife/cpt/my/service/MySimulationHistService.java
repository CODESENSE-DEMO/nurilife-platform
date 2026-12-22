package kr.co.nurilife.cpt.my.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MySimulationHistService.java
 * @Description : 해약환급금조회 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     신미경         최초생성
 * @ 2024.01.05     임재현         CSR-2024-0575 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MySimulationHistService {

	/**
	 * 해약환급금조회 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MySimulationHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMySimulationHist(MySimulationHistVO vo) throws Exception;

	/**
	 * 해약환급금조회 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MySimulationHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMySimulationHist(MySimulationHistVO vo) throws Exception;

	/**
	 * 해약환급금조회 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MySimulationHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMySimulationHist(MySimulationHistVO vo) throws Exception;

	/**
	 * 해약환급금조회 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MySimulationHistVO
	 * @return 조회한 해약환급금조회 변경이력
	 * @exception Exception
	 */
	MySimulationHistVO retrieveMySimulationHist(MySimulationHistVO vo) throws Exception;

	/**
	 * 해약환급금조회 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveMySimulationHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 해약환급금조회 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 변경이력 총 갯수
	 * @exception
	 */
	int retrieveMySimulationHistListCnt(CmmDefaultVO searchVO);

}
