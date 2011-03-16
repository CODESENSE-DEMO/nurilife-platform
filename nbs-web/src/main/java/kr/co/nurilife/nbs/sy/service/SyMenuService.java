package kr.co.nurilife.nbs.sy.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : SyMenuService.java
 * @Description : 메뉴 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.08     최동욱         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2011.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface SyMenuService {

	/**
	 * 메뉴을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SyMenuVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertSyMenu(SyMenuVO vo) throws Exception;

	/**
	 * 메뉴을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SyMenuVO
	 * @return void형
	 * @exception Exception
	 */
	void updateSyMenu(SyMenuVO vo) throws Exception;

	/**
	 * 메뉴을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SyMenuVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteSyMenu(SyMenuVO vo) throws Exception;

	/**
	 * 메뉴을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyMenuVO
	 * @return 조회한 메뉴
	 * @exception Exception
	 */
	SyMenuVO selectSyMenu(SyMenuVO vo) throws Exception;

	/**
	 * 메뉴 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메뉴 목록
	 * @exception Exception
	 */
	List<?> selectSyMenuList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 메뉴 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메뉴 총 갯수
	 * @exception
	 */
	int selectSyMenuListTotCnt(CmmDefaultVO searchVO);

}
