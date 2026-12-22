package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlClosingHistService.java
 * @Description : 결산작업 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     임재현         최초생성
 * @ 2017.01.19     정수진         CSR-2017-0266 신규 상품 대응
 * @ 2019.03.22     정수진         CSR-2019-0252 검색조건 기본값 변경
 * @ 2024.01.04     권혁진         CSR-2024-0878 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlClosingHistService {

	/**
	 * 결산작업 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlClosingHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlClosingHist(GlClosingHistVO vo) throws Exception;

	/**
	 * 결산작업 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlClosingHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlClosingHist(GlClosingHistVO vo) throws Exception;

	/**
	 * 결산작업 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlClosingHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlClosingHist(GlClosingHistVO vo) throws Exception;

	/**
	 * 결산작업 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingHistVO
	 * @return 조회한 결산작업 변경이력
	 * @exception Exception
	 */
	GlClosingHistVO selectGlClosingHist(GlClosingHistVO vo) throws Exception;

	/**
	 * 결산작업 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectGlClosingHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 결산작업 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 변경이력 총 갯수
	 * @exception
	 */
	int selectGlClosingHistListTotCnt(CmmDefaultVO searchVO);

}
