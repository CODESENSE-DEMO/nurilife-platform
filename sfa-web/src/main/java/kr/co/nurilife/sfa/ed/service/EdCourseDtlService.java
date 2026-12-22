package kr.co.nurilife.sfa.ed.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : EdCourseDtlService.java
 * @Description : 교육과정 상세 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     김성훈         최초생성
 * @ 2021.08.02     박지영         CSR-2021-0584 정렬순서 변경
 * @ 2022.02.11     최동욱         CSR-2022-0231 컬럼 추가에 따른 수정
 * @ 2023.10.02     조은비         CSR-2023-0133 개인정보 마스킹 적용
 * @ 2024.01.08     장혜린         CSR-2024-0508 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface EdCourseDtlService {

	/**
	 * 교육과정 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdCourseDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registEdCourseDtl(EdCourseDtlVO vo) throws Exception;

	/**
	 * 교육과정 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdCourseDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyEdCourseDtl(EdCourseDtlVO vo) throws Exception;

	/**
	 * 교육과정 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdCourseDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void removeEdCourseDtl(EdCourseDtlVO vo) throws Exception;

	/**
	 * 교육과정 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdCourseDtlVO
	 * @return 조회한 교육과정 상세
	 * @exception Exception
	 */
	EdCourseDtlVO retrieveEdCourseDtl(EdCourseDtlVO vo) throws Exception;

	/**
	 * 교육과정 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 교육과정 상세 목록
	 * @exception Exception
	 */
	List<?> retrieveEdCourseDtlList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 교육과정 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 교육과정 상세 총 갯수
	 * @exception
	 */
	int retrieveEdCourseDtlListCnt(CmmDefaultVO searchVO);

}
