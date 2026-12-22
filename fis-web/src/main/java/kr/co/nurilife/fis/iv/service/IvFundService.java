package kr.co.nurilife.fis.iv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : IvFundService.java
 * @Description : 수익증권 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     강민호         최초생성
 * @ 2016.07.26     황보람         CSR-2016-0379 불필요 로그 정리
 * @ 2018.08.06     박지영         CSR-2018-0584 화면 항목 변경
 * @ 2019.11.11     임재현         CSR-2019-0464 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface IvFundService {

	/**
	 * 수익증권을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvFundVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertIvFund(IvFundVO vo) throws Exception;

	/**
	 * 수익증권을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvFundVO
	 * @return void형
	 * @exception Exception
	 */
	void updateIvFund(IvFundVO vo) throws Exception;

	/**
	 * 수익증권을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvFundVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteIvFund(IvFundVO vo) throws Exception;

	/**
	 * 수익증권을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvFundVO
	 * @return 조회한 수익증권
	 * @exception Exception
	 */
	IvFundVO selectIvFund(IvFundVO vo) throws Exception;

	/**
	 * 수익증권 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 목록
	 * @exception Exception
	 */
	List<?> selectIvFundList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 수익증권 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 총 갯수
	 * @exception
	 */
	int selectIvFundListTotCnt(CmmDefaultVO searchVO);

}
