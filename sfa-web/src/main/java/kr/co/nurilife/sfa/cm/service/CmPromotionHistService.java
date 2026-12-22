package kr.co.nurilife.sfa.cm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CmPromotionHistService.java
 * @Description : 시책 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.15     신미경         최초생성
 * @ 2018.01.11     김성훈         CSR-2018-0841 성능 개선(인덱스 힌트 추가)
 * @ 2023.07.27     강민호         CSR-2023-0350 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CmPromotionHistService {

	/**
	 * 시책 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmPromotionHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registCmPromotionHist(CmPromotionHistVO vo) throws Exception;

	/**
	 * 시책 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmPromotionHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyCmPromotionHist(CmPromotionHistVO vo) throws Exception;

	/**
	 * 시책 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmPromotionHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeCmPromotionHist(CmPromotionHistVO vo) throws Exception;

	/**
	 * 시책 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmPromotionHistVO
	 * @return 조회한 시책 변경이력
	 * @exception Exception
	 */
	CmPromotionHistVO retrieveCmPromotionHist(CmPromotionHistVO vo) throws Exception;

	/**
	 * 시책 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveCmPromotionHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 시책 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 변경이력 총 갯수
	 * @exception
	 */
	int retrieveCmPromotionHistListCnt(CmmDefaultVO searchVO);

}
