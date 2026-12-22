package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlClosingErrService.java
 * @Description : 결산작업 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.11     최동욱         최초생성
 * @ 2015.03.13     임재현         CSR-2015-0558 권한 체크 추가
 * @ 2017.06.22     한승우         CSR-2017-0374 조회조건 추가
 * @ 2018.03.05     서준호         CSR-2018-0281 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlClosingErrService {

	/**
	 * 결산작업 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlClosingErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlClosingErr(GlClosingErrVO vo) throws Exception;

	/**
	 * 결산작업 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlClosingErrVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlClosingErr(GlClosingErrVO vo) throws Exception;

	/**
	 * 결산작업 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlClosingErrVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlClosingErr(GlClosingErrVO vo) throws Exception;

	/**
	 * 결산작업 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingErrVO
	 * @return 조회한 결산작업 오류
	 * @exception Exception
	 */
	GlClosingErrVO selectGlClosingErr(GlClosingErrVO vo) throws Exception;

	/**
	 * 결산작업 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 오류 목록
	 * @exception Exception
	 */
	List<?> selectGlClosingErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 결산작업 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 오류 총 갯수
	 * @exception
	 */
	int selectGlClosingErrListTotCnt(CmmDefaultVO searchVO);

}
