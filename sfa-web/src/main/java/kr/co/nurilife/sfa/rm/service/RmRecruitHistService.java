package kr.co.nurilife.sfa.rm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RmRecruitHistService.java
 * @Description : 위촉 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.17     장혜린         최초생성
 * @ 2018.04.23     신미경         CSR-2018-0611 상품 개정 반영
 * @ 2020.03.13     박지영         CSR-2020-0803 성능 개선(인덱스 힌트 추가)
 * @ 2022.07.09     최동욱         CSR-2022-0729 상품 개정 반영
 * @ 2023.01.20     윤태식         CSR-2023-0374 페이징 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RmRecruitHistService {

	/**
	 * 위촉 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmRecruitHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRmRecruitHist(RmRecruitHistVO vo) throws Exception;

	/**
	 * 위촉 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmRecruitHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRmRecruitHist(RmRecruitHistVO vo) throws Exception;

	/**
	 * 위촉 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmRecruitHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRmRecruitHist(RmRecruitHistVO vo) throws Exception;

	/**
	 * 위촉 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmRecruitHistVO
	 * @return 조회한 위촉 변경이력
	 * @exception Exception
	 */
	RmRecruitHistVO retrieveRmRecruitHist(RmRecruitHistVO vo) throws Exception;

	/**
	 * 위촉 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 위촉 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveRmRecruitHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 위촉 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 위촉 변경이력 총 갯수
	 * @exception
	 */
	int retrieveRmRecruitHistListCnt(CmmDefaultVO searchVO);

}
