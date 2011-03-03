package kr.co.nurilife.nbs.cmm.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : CmmCodeService.java
 * @Description : 공통코드그룹 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.14     서준호         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (서준호)
 * @since 2011.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CmmCodeService {

	/**
	 * 공통코드그룹을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmmCodeVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCmmCode(CmmCodeVO vo) throws Exception;

	/**
	 * 공통코드그룹을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmmCodeVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCmmCode(CmmCodeVO vo) throws Exception;

	/**
	 * 공통코드그룹을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmmCodeVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCmmCode(CmmCodeVO vo) throws Exception;

	/**
	 * 공통코드그룹을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmmCodeVO
	 * @return 조회한 공통코드그룹
	 * @exception Exception
	 */
	CmmCodeVO selectCmmCode(CmmCodeVO vo) throws Exception;

	/**
	 * 공통코드그룹 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공통코드그룹 목록
	 * @exception Exception
	 */
	List<?> selectCmmCodeList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 공통코드그룹 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공통코드그룹 총 갯수
	 * @exception
	 */
	int selectCmmCodeListTotCnt(CmmDefaultVO searchVO);

}
