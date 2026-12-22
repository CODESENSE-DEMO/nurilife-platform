package kr.co.nurilife.fis.iv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : IvLoanService.java
 * @Description : 대출자산 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     장혜린         최초생성
 * @ 2014.10.10     정수진         CSR-2014-0648 예외처리 보완
 * @ 2018.09.03     정수진         CSR-2018-0297 정렬순서 변경
 * @ 2020.05.21     김성훈         CSR-2020-0038 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface IvLoanService {

	/**
	 * 대출자산을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvLoanVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertIvLoan(IvLoanVO vo) throws Exception;

	/**
	 * 대출자산을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvLoanVO
	 * @return void형
	 * @exception Exception
	 */
	void updateIvLoan(IvLoanVO vo) throws Exception;

	/**
	 * 대출자산을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvLoanVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteIvLoan(IvLoanVO vo) throws Exception;

	/**
	 * 대출자산을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanVO
	 * @return 조회한 대출자산
	 * @exception Exception
	 */
	IvLoanVO selectIvLoan(IvLoanVO vo) throws Exception;

	/**
	 * 대출자산 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 목록
	 * @exception Exception
	 */
	List<?> selectIvLoanList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 대출자산 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 총 갯수
	 * @exception
	 */
	int selectIvLoanListTotCnt(CmmDefaultVO searchVO);

}
