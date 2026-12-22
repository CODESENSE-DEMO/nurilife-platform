package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlSlipHistService.java
 * @Description : 회계전표 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     오지은         최초생성
 * @ 2017.02.28     정수진         CSR-2017-0014 컬럼 추가에 따른 수정
 * @ 2019.02.12     조은비         CSR-2019-0623 정렬순서 변경
 * @ 2021.12.25     권혁진         CSR-2021-0700 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlSlipHistService {

	/**
	 * 회계전표 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlSlipHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlSlipHist(GlSlipHistVO vo) throws Exception;

	/**
	 * 회계전표 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlSlipHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlSlipHist(GlSlipHistVO vo) throws Exception;

	/**
	 * 회계전표 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlSlipHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlSlipHist(GlSlipHistVO vo) throws Exception;

	/**
	 * 회계전표 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlSlipHistVO
	 * @return 조회한 회계전표 변경이력
	 * @exception Exception
	 */
	GlSlipHistVO selectGlSlipHist(GlSlipHistVO vo) throws Exception;

	/**
	 * 회계전표 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectGlSlipHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 회계전표 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 변경이력 총 갯수
	 * @exception
	 */
	int selectGlSlipHistListTotCnt(CmmDefaultVO searchVO);

}
