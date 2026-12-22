package kr.co.nurilife.sfa.pf.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfTargetHistService.java
 * @Description : 영업목표 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     서준호         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PfTargetHistService {

	/**
	 * 영업목표 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfTargetHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPfTargetHist(PfTargetHistVO vo) throws Exception;

	/**
	 * 영업목표 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfTargetHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPfTargetHist(PfTargetHistVO vo) throws Exception;

	/**
	 * 영업목표 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfTargetHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removePfTargetHist(PfTargetHistVO vo) throws Exception;

	/**
	 * 영업목표 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfTargetHistVO
	 * @return 조회한 영업목표 변경이력
	 * @exception Exception
	 */
	PfTargetHistVO retrievePfTargetHist(PfTargetHistVO vo) throws Exception;

	/**
	 * 영업목표 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업목표 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrievePfTargetHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 영업목표 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업목표 변경이력 총 갯수
	 * @exception
	 */
	int retrievePfTargetHistListCnt(CmmDefaultVO searchVO);

}
