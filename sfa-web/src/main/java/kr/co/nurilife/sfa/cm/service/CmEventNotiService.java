package kr.co.nurilife.sfa.cm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CmEventNotiService.java
 * @Description : 고객이벤트 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     정수진         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CmEventNotiService {

	/**
	 * 고객이벤트 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmEventNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registCmEventNoti(CmEventNotiVO vo) throws Exception;

	/**
	 * 고객이벤트 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmEventNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyCmEventNoti(CmEventNotiVO vo) throws Exception;

	/**
	 * 고객이벤트 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmEventNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removeCmEventNoti(CmEventNotiVO vo) throws Exception;

	/**
	 * 고객이벤트 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmEventNotiVO
	 * @return 조회한 고객이벤트 통지
	 * @exception Exception
	 */
	CmEventNotiVO retrieveCmEventNoti(CmEventNotiVO vo) throws Exception;

	/**
	 * 고객이벤트 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객이벤트 통지 목록
	 * @exception Exception
	 */
	List<?> retrieveCmEventNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객이벤트 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객이벤트 통지 총 갯수
	 * @exception
	 */
	int retrieveCmEventNotiListCnt(CmmDefaultVO searchVO);

}
