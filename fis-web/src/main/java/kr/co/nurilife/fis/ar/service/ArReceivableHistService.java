package kr.co.nurilife.fis.ar.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ArReceivableHistService.java
 * @Description : 미수채권 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.27     장혜린         최초생성
 * @ 2015.05.15     신미경         CSR-2015-0004 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ArReceivableHistService {

	/**
	 * 미수채권 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArReceivableHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertArReceivableHist(ArReceivableHistVO vo) throws Exception;

	/**
	 * 미수채권 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArReceivableHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateArReceivableHist(ArReceivableHistVO vo) throws Exception;

	/**
	 * 미수채권 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArReceivableHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteArReceivableHist(ArReceivableHistVO vo) throws Exception;

	/**
	 * 미수채권 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableHistVO
	 * @return 조회한 미수채권 변경이력
	 * @exception Exception
	 */
	ArReceivableHistVO selectArReceivableHist(ArReceivableHistVO vo) throws Exception;

	/**
	 * 미수채권 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectArReceivableHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 미수채권 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 변경이력 총 갯수
	 * @exception
	 */
	int selectArReceivableHistListTotCnt(CmmDefaultVO searchVO);

}
