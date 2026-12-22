package kr.co.nurilife.cpt.my.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MyContInfoChgHistService.java
 * @Description : 계약정보변경 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.28     오지은         최초생성
 * @ 2019.08.14     임재현         CSR-2019-0629 검색조건 기본값 변경
 * @ 2021.11.14     신미경         CSR-2021-0260 신규 상품 대응
 * @ 2023.09.22     김성훈         CSR-2023-0391 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MyContInfoChgHistService {

	/**
	 * 계약정보변경 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyContInfoChgHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMyContInfoChgHist(MyContInfoChgHistVO vo) throws Exception;

	/**
	 * 계약정보변경 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyContInfoChgHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMyContInfoChgHist(MyContInfoChgHistVO vo) throws Exception;

	/**
	 * 계약정보변경 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyContInfoChgHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMyContInfoChgHist(MyContInfoChgHistVO vo) throws Exception;

	/**
	 * 계약정보변경 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyContInfoChgHistVO
	 * @return 조회한 계약정보변경 변경이력
	 * @exception Exception
	 */
	MyContInfoChgHistVO retrieveMyContInfoChgHist(MyContInfoChgHistVO vo) throws Exception;

	/**
	 * 계약정보변경 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveMyContInfoChgHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계약정보변경 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 변경이력 총 갯수
	 * @exception
	 */
	int retrieveMyContInfoChgHistListCnt(CmmDefaultVO searchVO);

}
