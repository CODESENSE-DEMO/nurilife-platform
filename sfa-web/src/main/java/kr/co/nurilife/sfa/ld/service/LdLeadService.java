package kr.co.nurilife.sfa.ld.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : LdLeadService.java
 * @Description : 가망고객 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     최동욱         최초생성
 * @ 2020.11.15     김성훈         CSR-2020-0281 성능 개선(인덱스 힌트 추가)
 * @ 2022.02.24     장혜린         CSR-2022-0414 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface LdLeadService {

	/**
	 * 가망고객을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdLeadVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registLdLead(LdLeadVO vo) throws Exception;

	/**
	 * 가망고객을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdLeadVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyLdLead(LdLeadVO vo) throws Exception;

	/**
	 * 가망고객을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdLeadVO
	 * @return void형
	 * @exception Exception
	 */
	void removeLdLead(LdLeadVO vo) throws Exception;

	/**
	 * 가망고객을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdLeadVO
	 * @return 조회한 가망고객
	 * @exception Exception
	 */
	LdLeadVO retrieveLdLead(LdLeadVO vo) throws Exception;

	/**
	 * 가망고객 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가망고객 목록
	 * @exception Exception
	 */
	List<?> retrieveLdLeadList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 가망고객 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가망고객 총 갯수
	 * @exception
	 */
	int retrieveLdLeadListCnt(CmmDefaultVO searchVO);

}
