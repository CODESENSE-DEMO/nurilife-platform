package kr.co.nurilife.sfa.ed.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : EdCourseTrgtService.java
 * @Description : 교육과정 처리대상 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     강민호         최초생성
 * @ 2017.11.05     신미경         CSR-2017-0039 신규 상품 대응
 * @ 2022.10.20     권혁진         CSR-2022-0767 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface EdCourseTrgtService {

	/**
	 * 교육과정 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdCourseTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registEdCourseTrgt(EdCourseTrgtVO vo) throws Exception;

	/**
	 * 교육과정 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdCourseTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyEdCourseTrgt(EdCourseTrgtVO vo) throws Exception;

	/**
	 * 교육과정 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdCourseTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void removeEdCourseTrgt(EdCourseTrgtVO vo) throws Exception;

	/**
	 * 교육과정 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdCourseTrgtVO
	 * @return 조회한 교육과정 처리대상
	 * @exception Exception
	 */
	EdCourseTrgtVO retrieveEdCourseTrgt(EdCourseTrgtVO vo) throws Exception;

	/**
	 * 교육과정 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 교육과정 처리대상 목록
	 * @exception Exception
	 */
	List<?> retrieveEdCourseTrgtList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 교육과정 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 교육과정 처리대상 총 갯수
	 * @exception
	 */
	int retrieveEdCourseTrgtListCnt(CmmDefaultVO searchVO);

}
