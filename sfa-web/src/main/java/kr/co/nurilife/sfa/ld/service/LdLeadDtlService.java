package kr.co.nurilife.sfa.ld.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : LdLeadDtlService.java
 * @Description : 가망고객 상세 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.08     한승우         최초생성
 * @ 2017.01.03     정수진         CSR-2017-0144 금감원 지적사항 반영
 * @ 2020.11.02     한승우         CSR-2020-0838 불필요 로그 정리
 * @ 2024.08.14     윤태식         CSR-2024-0841 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface LdLeadDtlService {

	/**
	 * 가망고객 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdLeadDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registLdLeadDtl(LdLeadDtlVO vo) throws Exception;

	/**
	 * 가망고객 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdLeadDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyLdLeadDtl(LdLeadDtlVO vo) throws Exception;

	/**
	 * 가망고객 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdLeadDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void removeLdLeadDtl(LdLeadDtlVO vo) throws Exception;

	/**
	 * 가망고객 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdLeadDtlVO
	 * @return 조회한 가망고객 상세
	 * @exception Exception
	 */
	LdLeadDtlVO retrieveLdLeadDtl(LdLeadDtlVO vo) throws Exception;

	/**
	 * 가망고객 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가망고객 상세 목록
	 * @exception Exception
	 */
	List<?> retrieveLdLeadDtlList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 가망고객 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가망고객 상세 총 갯수
	 * @exception
	 */
	int retrieveLdLeadDtlListCnt(CmmDefaultVO searchVO);

}
