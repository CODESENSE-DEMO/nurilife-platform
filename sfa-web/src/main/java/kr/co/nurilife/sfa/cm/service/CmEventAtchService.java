package kr.co.nurilife.sfa.cm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CmEventAtchService.java
 * @Description : 고객이벤트 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.21     신미경         최초생성
 * @ 2018.09.14     서준호         CSR-2018-0773 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CmEventAtchService {

	/**
	 * 고객이벤트 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmEventAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registCmEventAtch(CmEventAtchVO vo) throws Exception;

	/**
	 * 고객이벤트 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmEventAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyCmEventAtch(CmEventAtchVO vo) throws Exception;

	/**
	 * 고객이벤트 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmEventAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void removeCmEventAtch(CmEventAtchVO vo) throws Exception;

	/**
	 * 고객이벤트 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmEventAtchVO
	 * @return 조회한 고객이벤트 첨부
	 * @exception Exception
	 */
	CmEventAtchVO retrieveCmEventAtch(CmEventAtchVO vo) throws Exception;

	/**
	 * 고객이벤트 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객이벤트 첨부 목록
	 * @exception Exception
	 */
	List<?> retrieveCmEventAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객이벤트 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객이벤트 첨부 총 갯수
	 * @exception
	 */
	int retrieveCmEventAtchListCnt(CmmDefaultVO searchVO);

}
