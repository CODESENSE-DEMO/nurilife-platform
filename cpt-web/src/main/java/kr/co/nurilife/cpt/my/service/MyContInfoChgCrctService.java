package kr.co.nurilife.cpt.my.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MyContInfoChgCrctService.java
 * @Description : 계약정보변경 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.14     최동욱         최초생성
 * @ 2020.06.22     임재현         CSR-2020-0821 상품 개정 반영
 * @ 2021.06.24     서준호         CSR-2021-0422 정렬순서 변경
 * @ 2023.05.07     김성훈         CSR-2023-0519 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MyContInfoChgCrctService {

	/**
	 * 계약정보변경 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyContInfoChgCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMyContInfoChgCrct(MyContInfoChgCrctVO vo) throws Exception;

	/**
	 * 계약정보변경 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyContInfoChgCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMyContInfoChgCrct(MyContInfoChgCrctVO vo) throws Exception;

	/**
	 * 계약정보변경 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyContInfoChgCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMyContInfoChgCrct(MyContInfoChgCrctVO vo) throws Exception;

	/**
	 * 계약정보변경 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyContInfoChgCrctVO
	 * @return 조회한 계약정보변경 정정
	 * @exception Exception
	 */
	MyContInfoChgCrctVO retrieveMyContInfoChgCrct(MyContInfoChgCrctVO vo) throws Exception;

	/**
	 * 계약정보변경 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 정정 목록
	 * @exception Exception
	 */
	List<?> retrieveMyContInfoChgCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계약정보변경 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 정정 총 갯수
	 * @exception
	 */
	int retrieveMyContInfoChgCrctListCnt(CmmDefaultVO searchVO);

}
