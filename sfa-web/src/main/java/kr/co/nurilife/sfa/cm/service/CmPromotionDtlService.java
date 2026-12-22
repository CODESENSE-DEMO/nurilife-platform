package kr.co.nurilife.sfa.cm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CmPromotionDtlService.java
 * @Description : 시책 상세 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     권혁진         최초생성
 * @ 2018.08.09     서준호         CSR-2018-0826 금감원 지적사항 반영
 * @ 2019.01.24     정수진         CSR-2019-0699 페이징 오류 수정
 * @ 2022.05.16     장혜린         CSR-2022-0346 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CmPromotionDtlService {

	/**
	 * 시책 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmPromotionDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registCmPromotionDtl(CmPromotionDtlVO vo) throws Exception;

	/**
	 * 시책 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmPromotionDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyCmPromotionDtl(CmPromotionDtlVO vo) throws Exception;

	/**
	 * 시책 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmPromotionDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void removeCmPromotionDtl(CmPromotionDtlVO vo) throws Exception;

	/**
	 * 시책 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmPromotionDtlVO
	 * @return 조회한 시책 상세
	 * @exception Exception
	 */
	CmPromotionDtlVO retrieveCmPromotionDtl(CmPromotionDtlVO vo) throws Exception;

	/**
	 * 시책 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 상세 목록
	 * @exception Exception
	 */
	List<?> retrieveCmPromotionDtlList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 시책 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 상세 총 갯수
	 * @exception
	 */
	int retrieveCmPromotionDtlListCnt(CmmDefaultVO searchVO);

}
