package kr.co.nurilife.sfa.ed.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : EdCourseHistService.java
 * @Description : 교육과정 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     이정민         최초생성
 * @ 2016.07.14     오지은         CSR-2016-0656 신규 상품 대응
 * @ 2020.08.23     황보람         CSR-2020-0423 페이징 오류 수정
 * @ 2023.08.02     권혁진         CSR-2023-0212 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface EdCourseHistService {

	/**
	 * 교육과정 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdCourseHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registEdCourseHist(EdCourseHistVO vo) throws Exception;

	/**
	 * 교육과정 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdCourseHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyEdCourseHist(EdCourseHistVO vo) throws Exception;

	/**
	 * 교육과정 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdCourseHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeEdCourseHist(EdCourseHistVO vo) throws Exception;

	/**
	 * 교육과정 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdCourseHistVO
	 * @return 조회한 교육과정 변경이력
	 * @exception Exception
	 */
	EdCourseHistVO retrieveEdCourseHist(EdCourseHistVO vo) throws Exception;

	/**
	 * 교육과정 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 교육과정 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveEdCourseHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 교육과정 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 교육과정 변경이력 총 갯수
	 * @exception
	 */
	int retrieveEdCourseHistListCnt(CmmDefaultVO searchVO);

}
