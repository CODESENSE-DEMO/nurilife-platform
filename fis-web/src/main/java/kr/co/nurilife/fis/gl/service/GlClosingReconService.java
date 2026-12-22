package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlClosingReconService.java
 * @Description : 결산작업 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     강민호         최초생성
 * @ 2014.09.17     김성훈         CSR-2014-0259 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlClosingReconService {

	/**
	 * 결산작업 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlClosingReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlClosingRecon(GlClosingReconVO vo) throws Exception;

	/**
	 * 결산작업 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlClosingReconVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlClosingRecon(GlClosingReconVO vo) throws Exception;

	/**
	 * 결산작업 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlClosingReconVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlClosingRecon(GlClosingReconVO vo) throws Exception;

	/**
	 * 결산작업 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingReconVO
	 * @return 조회한 결산작업 대사
	 * @exception Exception
	 */
	GlClosingReconVO selectGlClosingRecon(GlClosingReconVO vo) throws Exception;

	/**
	 * 결산작업 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 대사 목록
	 * @exception Exception
	 */
	List<?> selectGlClosingReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 결산작업 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 대사 총 갯수
	 * @exception
	 */
	int selectGlClosingReconListTotCnt(CmmDefaultVO searchVO);

}
