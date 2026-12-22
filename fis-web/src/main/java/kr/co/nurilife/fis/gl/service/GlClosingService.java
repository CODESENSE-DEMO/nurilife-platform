package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlClosingService.java
 * @Description : 결산작업 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.05     김성훈         최초생성
 * @ 2014.08.23     장혜린         CSR-2014-0046 차세대 전환 대응
 * @ 2016.03.25     권혁진         CSR-2016-0063 상품 개정 반영
 * @ 2020.04.03     정수진         CSR-2020-0216 금감원 지적사항 반영
 * @ 2024.02.17     윤태식         CSR-2024-0539 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlClosingService {

	/**
	 * 결산작업을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlClosingVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlClosing(GlClosingVO vo) throws Exception;

	/**
	 * 결산작업을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlClosingVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlClosing(GlClosingVO vo) throws Exception;

	/**
	 * 결산작업을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlClosingVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlClosing(GlClosingVO vo) throws Exception;

	/**
	 * 결산작업을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingVO
	 * @return 조회한 결산작업
	 * @exception Exception
	 */
	GlClosingVO selectGlClosing(GlClosingVO vo) throws Exception;

	/**
	 * 결산작업 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 목록
	 * @exception Exception
	 */
	List<?> selectGlClosingList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 결산작업 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 총 갯수
	 * @exception
	 */
	int selectGlClosingListTotCnt(CmmDefaultVO searchVO);

}
