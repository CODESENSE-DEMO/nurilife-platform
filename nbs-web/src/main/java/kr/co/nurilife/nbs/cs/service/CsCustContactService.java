package kr.co.nurilife.nbs.cs.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : CsCustContactService.java
 * @Description : 고객접촉이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.10     최동욱         최초생성
 * @ 2014.08.08     오지은         CSR-2014-0391 불필요 로그 정리
 * @ 2024.01.16     오지은         CSR-2024-0611 개인정보 마스킹 적용
 * @ 2024.11.08     권혁진         CSR-2024-0547 화면 항목 변경
 * @ 2024.12.15     오지은         CSR-2024-0339 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2011.03.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CsCustContactService {

	/**
	 * 고객접촉이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CsCustContactVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCsCustContact(CsCustContactVO vo) throws Exception;

	/**
	 * 고객접촉이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CsCustContactVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCsCustContact(CsCustContactVO vo) throws Exception;

	/**
	 * 고객접촉이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CsCustContactVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCsCustContact(CsCustContactVO vo) throws Exception;

	/**
	 * 고객접촉이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustContactVO
	 * @return 조회한 고객접촉이력
	 * @exception Exception
	 */
	CsCustContactVO selectCsCustContact(CsCustContactVO vo) throws Exception;

	/**
	 * 고객접촉이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객접촉이력 목록
	 * @exception Exception
	 */
	List<?> selectCsCustContactList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객접촉이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객접촉이력 총 갯수
	 * @exception
	 */
	int selectCsCustContactListTotCnt(CmmDefaultVO searchVO);

}
