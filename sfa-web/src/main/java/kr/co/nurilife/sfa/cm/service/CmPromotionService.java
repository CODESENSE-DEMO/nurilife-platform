package kr.co.nurilife.sfa.cm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CmPromotionService.java
 * @Description : 시책 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     한승우         최초생성
 * @ 2017.03.22     황보람         CSR-2017-0170 검색조건 기본값 변경
 * @ 2017.05.03     정수진         CSR-2017-0621 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CmPromotionService {

	/**
	 * 시책을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmPromotionVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registCmPromotion(CmPromotionVO vo) throws Exception;

	/**
	 * 시책을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmPromotionVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyCmPromotion(CmPromotionVO vo) throws Exception;

	/**
	 * 시책을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmPromotionVO
	 * @return void형
	 * @exception Exception
	 */
	void removeCmPromotion(CmPromotionVO vo) throws Exception;

	/**
	 * 시책을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmPromotionVO
	 * @return 조회한 시책
	 * @exception Exception
	 */
	CmPromotionVO retrieveCmPromotion(CmPromotionVO vo) throws Exception;

	/**
	 * 시책 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 목록
	 * @exception Exception
	 */
	List<?> retrieveCmPromotionList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 시책 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 총 갯수
	 * @exception
	 */
	int retrieveCmPromotionListCnt(CmmDefaultVO searchVO);

}
