package kr.co.nurilife.cpt.my.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MyContInfoChgAtchService.java
 * @Description : 계약정보변경 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.26     강민호         최초생성
 * @ 2019.07.16     임재현         CSR-2019-0023 금감원 지적사항 반영
 * @ 2019.10.24     권혁진         CSR-2019-0462 운영 오류 수정
 * @ 2021.04.14     박지영         CSR-2021-0016 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MyContInfoChgAtchService {

	/**
	 * 계약정보변경 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyContInfoChgAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMyContInfoChgAtch(MyContInfoChgAtchVO vo) throws Exception;

	/**
	 * 계약정보변경 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyContInfoChgAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMyContInfoChgAtch(MyContInfoChgAtchVO vo) throws Exception;

	/**
	 * 계약정보변경 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyContInfoChgAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMyContInfoChgAtch(MyContInfoChgAtchVO vo) throws Exception;

	/**
	 * 계약정보변경 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyContInfoChgAtchVO
	 * @return 조회한 계약정보변경 첨부
	 * @exception Exception
	 */
	MyContInfoChgAtchVO retrieveMyContInfoChgAtch(MyContInfoChgAtchVO vo) throws Exception;

	/**
	 * 계약정보변경 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 첨부 목록
	 * @exception Exception
	 */
	List<?> retrieveMyContInfoChgAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계약정보변경 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 첨부 총 갯수
	 * @exception
	 */
	int retrieveMyContInfoChgAtchListCnt(CmmDefaultVO searchVO);

}
