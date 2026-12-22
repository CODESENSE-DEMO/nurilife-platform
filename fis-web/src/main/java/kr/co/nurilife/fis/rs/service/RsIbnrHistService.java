package kr.co.nurilife.fis.rs.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RsIbnrHistService.java
 * @Description : 미보고발생손해액 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     박지영         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RsIbnrHistService {

	/**
	 * 미보고발생손해액 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsIbnrHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertRsIbnrHist(RsIbnrHistVO vo) throws Exception;

	/**
	 * 미보고발생손해액 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsIbnrHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateRsIbnrHist(RsIbnrHistVO vo) throws Exception;

	/**
	 * 미보고발생손해액 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsIbnrHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteRsIbnrHist(RsIbnrHistVO vo) throws Exception;

	/**
	 * 미보고발생손해액 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrHistVO
	 * @return 조회한 미보고발생손해액 변경이력
	 * @exception Exception
	 */
	RsIbnrHistVO selectRsIbnrHist(RsIbnrHistVO vo) throws Exception;

	/**
	 * 미보고발생손해액 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectRsIbnrHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 미보고발생손해액 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 변경이력 총 갯수
	 * @exception
	 */
	int selectRsIbnrHistListTotCnt(CmmDefaultVO searchVO);

}
