package kr.co.nurilife.nbs.pm.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PmCalcHistService.java
 * @Description : 보험료계산이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.25     장혜린         최초생성
 * @ 2017.11.17     황보람         CSR-2017-0421 컬럼 추가에 따른 수정
 * @ 2019.07.08     최동욱         CSR-2019-0454 컬럼 추가에 따른 수정
 * @ 2021.10.04     윤태식         CSR-2021-0659 조회조건 추가
 * @ 2024.12.07     박지영         CSR-2024-0813 권한 체크 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2016.05.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PmCalcHistService {

	/**
	 * 보험료계산이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PmCalcHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPmCalcHist(PmCalcHistVO vo) throws Exception;

	/**
	 * 보험료계산이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PmCalcHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPmCalcHist(PmCalcHistVO vo) throws Exception;

	/**
	 * 보험료계산이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PmCalcHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removePmCalcHist(PmCalcHistVO vo) throws Exception;

	/**
	 * 보험료계산이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PmCalcHistVO
	 * @return 조회한 보험료계산이력
	 * @exception Exception
	 */
	PmCalcHistVO retrievePmCalcHist(PmCalcHistVO vo) throws Exception;

	/**
	 * 보험료계산이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험료계산이력 목록
	 * @exception Exception
	 */
	List<?> retrievePmCalcHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 보험료계산이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험료계산이력 총 갯수
	 * @exception
	 */
	int retrievePmCalcHistListCnt(CmmDefaultVO searchVO);

}
