package kr.co.nurilife.nbs.sy.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : SyUserService.java
 * @Description : 사용자 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.18     정수진         최초생성
 * @ 2014.06.13     정수진         CSR-2014-0501 개인정보 마스킹 적용
 * @ 2023.03.20     강민호         CSR-2023-0258 차세대 전환 대응
 * @ 2023.07.08     오지은         CSR-2023-0457 신규 상품 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2011.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface SyUserService {

	/**
	 * 사용자을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SyUserVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertSyUser(SyUserVO vo) throws Exception;

	/**
	 * 사용자을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SyUserVO
	 * @return void형
	 * @exception Exception
	 */
	void updateSyUser(SyUserVO vo) throws Exception;

	/**
	 * 사용자을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SyUserVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteSyUser(SyUserVO vo) throws Exception;

	/**
	 * 사용자을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyUserVO
	 * @return 조회한 사용자
	 * @exception Exception
	 */
	SyUserVO selectSyUser(SyUserVO vo) throws Exception;

	/**
	 * 사용자 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 사용자 목록
	 * @exception Exception
	 */
	List<?> selectSyUserList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 사용자 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 사용자 총 갯수
	 * @exception
	 */
	int selectSyUserListTotCnt(CmmDefaultVO searchVO);

}
