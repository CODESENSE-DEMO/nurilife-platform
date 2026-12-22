package kr.co.nurilife.fis.iv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : IvFundReconService.java
 * @Description : 수익증권 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     장혜린         최초생성
 * @ 2017.04.19     정수진         CSR-2017-0163 불필요 로그 정리
 * @ 2021.02.25     황보람         CSR-2021-0846 조회조건 추가
 * @ 2024.01.25     조은비         CSR-2024-0534 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface IvFundReconService {

	/**
	 * 수익증권 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvFundReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertIvFundRecon(IvFundReconVO vo) throws Exception;

	/**
	 * 수익증권 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvFundReconVO
	 * @return void형
	 * @exception Exception
	 */
	void updateIvFundRecon(IvFundReconVO vo) throws Exception;

	/**
	 * 수익증권 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvFundReconVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteIvFundRecon(IvFundReconVO vo) throws Exception;

	/**
	 * 수익증권 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvFundReconVO
	 * @return 조회한 수익증권 대사
	 * @exception Exception
	 */
	IvFundReconVO selectIvFundRecon(IvFundReconVO vo) throws Exception;

	/**
	 * 수익증권 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 대사 목록
	 * @exception Exception
	 */
	List<?> selectIvFundReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 수익증권 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 대사 총 갯수
	 * @exception
	 */
	int selectIvFundReconListTotCnt(CmmDefaultVO searchVO);

}
