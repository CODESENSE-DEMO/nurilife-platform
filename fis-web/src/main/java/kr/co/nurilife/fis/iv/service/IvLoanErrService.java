package kr.co.nurilife.fis.iv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : IvLoanErrService.java
 * @Description : 대출자산 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.19     윤태식         최초생성
 * @ 2019.09.27     권혁진         CSR-2019-0605 검색조건 기본값 변경
 * @ 2020.11.20     임재현         CSR-2020-0428 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface IvLoanErrService {

	/**
	 * 대출자산 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvLoanErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertIvLoanErr(IvLoanErrVO vo) throws Exception;

	/**
	 * 대출자산 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvLoanErrVO
	 * @return void형
	 * @exception Exception
	 */
	void updateIvLoanErr(IvLoanErrVO vo) throws Exception;

	/**
	 * 대출자산 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvLoanErrVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteIvLoanErr(IvLoanErrVO vo) throws Exception;

	/**
	 * 대출자산 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanErrVO
	 * @return 조회한 대출자산 오류
	 * @exception Exception
	 */
	IvLoanErrVO selectIvLoanErr(IvLoanErrVO vo) throws Exception;

	/**
	 * 대출자산 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 오류 목록
	 * @exception Exception
	 */
	List<?> selectIvLoanErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 대출자산 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 오류 총 갯수
	 * @exception
	 */
	int selectIvLoanErrListTotCnt(CmmDefaultVO searchVO);

}
