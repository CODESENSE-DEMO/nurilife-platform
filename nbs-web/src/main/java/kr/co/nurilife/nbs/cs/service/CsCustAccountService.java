package kr.co.nurilife.nbs.cs.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : CsCustAccountService.java
 * @Description : 고객계좌 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.15     오지은         최초생성
 * @ 2022.03.27     최동욱         CSR-2022-0282 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2011.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CsCustAccountService {

	/**
	 * 고객계좌을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CsCustAccountVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCsCustAccount(CsCustAccountVO vo) throws Exception;

	/**
	 * 고객계좌을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CsCustAccountVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCsCustAccount(CsCustAccountVO vo) throws Exception;

	/**
	 * 고객계좌을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CsCustAccountVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCsCustAccount(CsCustAccountVO vo) throws Exception;

	/**
	 * 고객계좌을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustAccountVO
	 * @return 조회한 고객계좌
	 * @exception Exception
	 */
	CsCustAccountVO selectCsCustAccount(CsCustAccountVO vo) throws Exception;

	/**
	 * 고객계좌 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객계좌 목록
	 * @exception Exception
	 */
	List<?> selectCsCustAccountList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객계좌 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객계좌 총 갯수
	 * @exception
	 */
	int selectCsCustAccountListTotCnt(CmmDefaultVO searchVO);

}
