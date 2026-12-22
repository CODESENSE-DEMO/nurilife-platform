package kr.co.nurilife.sfa.rm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RmRecruitService.java
 * @Description : 위촉 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     김성훈         최초생성
 * @ 2017.03.16     오지은         CSR-2017-0542 정렬순서 변경
 * @ 2017.08.04     한승우         CSR-2017-0252 조회조건 추가
 * @ 2020.12.28     신미경         CSR-2020-0097 성능 개선(인덱스 힌트 추가)
 * @ 2021.07.09     조은비         CSR-2021-0800 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RmRecruitService {

	/**
	 * 위촉을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmRecruitVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRmRecruit(RmRecruitVO vo) throws Exception;

	/**
	 * 위촉을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmRecruitVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRmRecruit(RmRecruitVO vo) throws Exception;

	/**
	 * 위촉을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmRecruitVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRmRecruit(RmRecruitVO vo) throws Exception;

	/**
	 * 위촉을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmRecruitVO
	 * @return 조회한 위촉
	 * @exception Exception
	 */
	RmRecruitVO retrieveRmRecruit(RmRecruitVO vo) throws Exception;

	/**
	 * 위촉 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 위촉 목록
	 * @exception Exception
	 */
	List<?> retrieveRmRecruitList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 위촉 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 위촉 총 갯수
	 * @exception
	 */
	int retrieveRmRecruitListCnt(CmmDefaultVO searchVO);

}
