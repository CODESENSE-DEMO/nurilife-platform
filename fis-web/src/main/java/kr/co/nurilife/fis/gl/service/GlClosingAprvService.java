package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlClosingAprvService.java
 * @Description : 결산작업 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.15     오지은         최초생성
 * @ 2019.01.22     박지영         CSR-2019-0763 컬럼 추가에 따른 수정
 * @ 2023.03.25     조은비         CSR-2023-0442 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlClosingAprvService {

	/**
	 * 결산작업 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlClosingAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlClosingAprv(GlClosingAprvVO vo) throws Exception;

	/**
	 * 결산작업 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlClosingAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlClosingAprv(GlClosingAprvVO vo) throws Exception;

	/**
	 * 결산작업 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlClosingAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlClosingAprv(GlClosingAprvVO vo) throws Exception;

	/**
	 * 결산작업 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingAprvVO
	 * @return 조회한 결산작업 결재
	 * @exception Exception
	 */
	GlClosingAprvVO selectGlClosingAprv(GlClosingAprvVO vo) throws Exception;

	/**
	 * 결산작업 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 결재 목록
	 * @exception Exception
	 */
	List<?> selectGlClosingAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 결산작업 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 결재 총 갯수
	 * @exception
	 */
	int selectGlClosingAprvListTotCnt(CmmDefaultVO searchVO);

}
