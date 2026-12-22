package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlSlipDtlService.java
 * @Description : 회계전표 상세 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     이정민         최초생성
 * @ 2024.05.09     정수진         CSR-2024-0722 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlSlipDtlService {

	/**
	 * 회계전표 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlSlipDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlSlipDtl(GlSlipDtlVO vo) throws Exception;

	/**
	 * 회계전표 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlSlipDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlSlipDtl(GlSlipDtlVO vo) throws Exception;

	/**
	 * 회계전표 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlSlipDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlSlipDtl(GlSlipDtlVO vo) throws Exception;

	/**
	 * 회계전표 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlSlipDtlVO
	 * @return 조회한 회계전표 상세
	 * @exception Exception
	 */
	GlSlipDtlVO selectGlSlipDtl(GlSlipDtlVO vo) throws Exception;

	/**
	 * 회계전표 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 상세 목록
	 * @exception Exception
	 */
	List<?> selectGlSlipDtlList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 회계전표 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 상세 총 갯수
	 * @exception
	 */
	int selectGlSlipDtlListTotCnt(CmmDefaultVO searchVO);

}
