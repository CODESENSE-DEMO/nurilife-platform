package kr.co.nurilife.cpt.my.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MySimulationErrService.java
 * @Description : 해약환급금조회 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     김성훈         최초생성
 * @ 2023.08.17     황보람         CSR-2023-0311 검색조건 기본값 변경
 * @ 2024.11.17     강민호         CSR-2024-0188 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MySimulationErrService {

	/**
	 * 해약환급금조회 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MySimulationErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMySimulationErr(MySimulationErrVO vo) throws Exception;

	/**
	 * 해약환급금조회 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MySimulationErrVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMySimulationErr(MySimulationErrVO vo) throws Exception;

	/**
	 * 해약환급금조회 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MySimulationErrVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMySimulationErr(MySimulationErrVO vo) throws Exception;

	/**
	 * 해약환급금조회 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MySimulationErrVO
	 * @return 조회한 해약환급금조회 오류
	 * @exception Exception
	 */
	MySimulationErrVO retrieveMySimulationErr(MySimulationErrVO vo) throws Exception;

	/**
	 * 해약환급금조회 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 오류 목록
	 * @exception Exception
	 */
	List<?> retrieveMySimulationErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 해약환급금조회 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 오류 총 갯수
	 * @exception
	 */
	int retrieveMySimulationErrListCnt(CmmDefaultVO searchVO);

}
