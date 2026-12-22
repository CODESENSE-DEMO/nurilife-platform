package kr.co.nurilife.sfa.rm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RmDismissHistService.java
 * @Description : 해촉 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.12     서준호         최초생성
 * @ 2020.06.26     이정민         CSR-2020-0279 정렬순서 변경
 * @ 2021.03.24     권혁진         CSR-2021-0812 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RmDismissHistService {

	/**
	 * 해촉 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmDismissHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRmDismissHist(RmDismissHistVO vo) throws Exception;

	/**
	 * 해촉 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmDismissHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRmDismissHist(RmDismissHistVO vo) throws Exception;

	/**
	 * 해촉 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmDismissHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRmDismissHist(RmDismissHistVO vo) throws Exception;

	/**
	 * 해촉 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmDismissHistVO
	 * @return 조회한 해촉 변경이력
	 * @exception Exception
	 */
	RmDismissHistVO retrieveRmDismissHist(RmDismissHistVO vo) throws Exception;

	/**
	 * 해촉 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해촉 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveRmDismissHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 해촉 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해촉 변경이력 총 갯수
	 * @exception
	 */
	int retrieveRmDismissHistListCnt(CmmDefaultVO searchVO);

}
