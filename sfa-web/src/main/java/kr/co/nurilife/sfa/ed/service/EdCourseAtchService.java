package kr.co.nurilife.sfa.ed.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : EdCourseAtchService.java
 * @Description : 교육과정 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     김성훈         최초생성
 * @ 2020.01.09     정수진         CSR-2020-0327 컬럼 추가에 따른 수정
 * @ 2023.01.22     김성훈         CSR-2023-0409 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface EdCourseAtchService {

	/**
	 * 교육과정 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdCourseAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registEdCourseAtch(EdCourseAtchVO vo) throws Exception;

	/**
	 * 교육과정 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdCourseAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyEdCourseAtch(EdCourseAtchVO vo) throws Exception;

	/**
	 * 교육과정 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdCourseAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void removeEdCourseAtch(EdCourseAtchVO vo) throws Exception;

	/**
	 * 교육과정 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdCourseAtchVO
	 * @return 조회한 교육과정 첨부
	 * @exception Exception
	 */
	EdCourseAtchVO retrieveEdCourseAtch(EdCourseAtchVO vo) throws Exception;

	/**
	 * 교육과정 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 교육과정 첨부 목록
	 * @exception Exception
	 */
	List<?> retrieveEdCourseAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 교육과정 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 교육과정 첨부 총 갯수
	 * @exception
	 */
	int retrieveEdCourseAtchListCnt(CmmDefaultVO searchVO);

}
