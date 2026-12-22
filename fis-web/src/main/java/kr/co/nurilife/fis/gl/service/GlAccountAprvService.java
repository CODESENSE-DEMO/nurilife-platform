package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlAccountAprvService.java
 * @Description : 계정과목 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     박지영         최초생성
 * @ 2016.07.07     정수진         CSR-2016-0242 검색조건 기본값 변경
 * @ 2019.06.02     이정민         CSR-2019-0627 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlAccountAprvService {

	/**
	 * 계정과목 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlAccountAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlAccountAprv(GlAccountAprvVO vo) throws Exception;

	/**
	 * 계정과목 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlAccountAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlAccountAprv(GlAccountAprvVO vo) throws Exception;

	/**
	 * 계정과목 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlAccountAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlAccountAprv(GlAccountAprvVO vo) throws Exception;

	/**
	 * 계정과목 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountAprvVO
	 * @return 조회한 계정과목 결재
	 * @exception Exception
	 */
	GlAccountAprvVO selectGlAccountAprv(GlAccountAprvVO vo) throws Exception;

	/**
	 * 계정과목 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 결재 목록
	 * @exception Exception
	 */
	List<?> selectGlAccountAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계정과목 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 결재 총 갯수
	 * @exception
	 */
	int selectGlAccountAprvListTotCnt(CmmDefaultVO searchVO);

}
