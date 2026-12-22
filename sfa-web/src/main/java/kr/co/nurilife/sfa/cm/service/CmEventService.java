package kr.co.nurilife.sfa.cm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CmEventService.java
 * @Description : 고객이벤트 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     황보람         최초생성
 * @ 2016.08.13     조은비         CSR-2016-0794 운영 오류 수정
 * @ 2021.03.26     조은비         CSR-2021-0252 불필요 로그 정리
 * @ 2024.03.12     조은비         CSR-2024-0072 운영 오류 수정
 * @ 2024.06.24     권혁진         CSR-2024-0843 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CmEventService {

	/**
	 * 고객이벤트을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmEventVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registCmEvent(CmEventVO vo) throws Exception;

	/**
	 * 고객이벤트을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmEventVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyCmEvent(CmEventVO vo) throws Exception;

	/**
	 * 고객이벤트을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmEventVO
	 * @return void형
	 * @exception Exception
	 */
	void removeCmEvent(CmEventVO vo) throws Exception;

	/**
	 * 고객이벤트을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmEventVO
	 * @return 조회한 고객이벤트
	 * @exception Exception
	 */
	CmEventVO retrieveCmEvent(CmEventVO vo) throws Exception;

	/**
	 * 고객이벤트 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객이벤트 목록
	 * @exception Exception
	 */
	List<?> retrieveCmEventList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객이벤트 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객이벤트 총 갯수
	 * @exception
	 */
	int retrieveCmEventListCnt(CmmDefaultVO searchVO);

}
