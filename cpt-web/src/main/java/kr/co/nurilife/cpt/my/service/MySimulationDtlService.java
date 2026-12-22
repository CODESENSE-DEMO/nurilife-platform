package kr.co.nurilife.cpt.my.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MySimulationDtlService.java
 * @Description : 해약환급금조회 상세 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     황보람         최초생성
 * @ 2019.05.13     권혁진         CSR-2019-0718 신규 상품 대응
 * @ 2024.06.28     임재현         CSR-2024-0827 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MySimulationDtlService {

	/**
	 * 해약환급금조회 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MySimulationDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMySimulationDtl(MySimulationDtlVO vo) throws Exception;

	/**
	 * 해약환급금조회 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MySimulationDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMySimulationDtl(MySimulationDtlVO vo) throws Exception;

	/**
	 * 해약환급금조회 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MySimulationDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMySimulationDtl(MySimulationDtlVO vo) throws Exception;

	/**
	 * 해약환급금조회 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MySimulationDtlVO
	 * @return 조회한 해약환급금조회 상세
	 * @exception Exception
	 */
	MySimulationDtlVO retrieveMySimulationDtl(MySimulationDtlVO vo) throws Exception;

	/**
	 * 해약환급금조회 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 상세 목록
	 * @exception Exception
	 */
	List<?> retrieveMySimulationDtlList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 해약환급금조회 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약환급금조회 상세 총 갯수
	 * @exception
	 */
	int retrieveMySimulationDtlListCnt(CmmDefaultVO searchVO);

}
