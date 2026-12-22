package kr.co.nurilife.fis.iv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : IvLoanHistService.java
 * @Description : 대출자산 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     임재현         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface IvLoanHistService {

	/**
	 * 대출자산 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvLoanHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertIvLoanHist(IvLoanHistVO vo) throws Exception;

	/**
	 * 대출자산 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvLoanHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateIvLoanHist(IvLoanHistVO vo) throws Exception;

	/**
	 * 대출자산 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvLoanHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteIvLoanHist(IvLoanHistVO vo) throws Exception;

	/**
	 * 대출자산 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanHistVO
	 * @return 조회한 대출자산 변경이력
	 * @exception Exception
	 */
	IvLoanHistVO selectIvLoanHist(IvLoanHistVO vo) throws Exception;

	/**
	 * 대출자산 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectIvLoanHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 대출자산 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 변경이력 총 갯수
	 * @exception
	 */
	int selectIvLoanHistListTotCnt(CmmDefaultVO searchVO);

}
