package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlSlipAprvService.java
 * @Description : 회계전표 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     김성훈         최초생성
 * @ 2017.02.23     강민호         CSR-2017-0468 화면 항목 변경
 * @ 2018.09.21     신미경         CSR-2018-0015 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlSlipAprvService {

	/**
	 * 회계전표 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlSlipAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlSlipAprv(GlSlipAprvVO vo) throws Exception;

	/**
	 * 회계전표 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlSlipAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlSlipAprv(GlSlipAprvVO vo) throws Exception;

	/**
	 * 회계전표 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlSlipAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlSlipAprv(GlSlipAprvVO vo) throws Exception;

	/**
	 * 회계전표 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlSlipAprvVO
	 * @return 조회한 회계전표 결재
	 * @exception Exception
	 */
	GlSlipAprvVO selectGlSlipAprv(GlSlipAprvVO vo) throws Exception;

	/**
	 * 회계전표 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 결재 목록
	 * @exception Exception
	 */
	List<?> selectGlSlipAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 회계전표 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 결재 총 갯수
	 * @exception
	 */
	int selectGlSlipAprvListTotCnt(CmmDefaultVO searchVO);

}
