package kr.co.nurilife.sfa.cm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CmPromotionAprvService.java
 * @Description : 시책 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     서준호         최초생성
 * @ 2017.09.13     최동욱         CSR-2017-0759 예외처리 보완
 * @ 2020.01.02     한승우         CSR-2020-0285 정렬순서 변경
 * @ 2022.11.17     정수진         CSR-2022-0554 정렬순서 변경
 * @ 2024.04.12     박지영         CSR-2024-0306 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CmPromotionAprvService {

	/**
	 * 시책 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmPromotionAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registCmPromotionAprv(CmPromotionAprvVO vo) throws Exception;

	/**
	 * 시책 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmPromotionAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyCmPromotionAprv(CmPromotionAprvVO vo) throws Exception;

	/**
	 * 시책 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmPromotionAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void removeCmPromotionAprv(CmPromotionAprvVO vo) throws Exception;

	/**
	 * 시책 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmPromotionAprvVO
	 * @return 조회한 시책 결재
	 * @exception Exception
	 */
	CmPromotionAprvVO retrieveCmPromotionAprv(CmPromotionAprvVO vo) throws Exception;

	/**
	 * 시책 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 결재 목록
	 * @exception Exception
	 */
	List<?> retrieveCmPromotionAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 시책 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 결재 총 갯수
	 * @exception
	 */
	int retrieveCmPromotionAprvListCnt(CmmDefaultVO searchVO);

}
