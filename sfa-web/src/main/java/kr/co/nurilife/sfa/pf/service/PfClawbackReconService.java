package kr.co.nurilife.sfa.pf.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfClawbackReconService.java
 * @Description : 환수 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.27     김성훈         최초생성
 * @ 2016.04.28     조은비         CSR-2016-0437 예외처리 보완
 * @ 2018.06.08     신미경         CSR-2018-0199 신규 상품 대응
 * @ 2024.01.23     최동욱         CSR-2024-0822 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PfClawbackReconService {

	/**
	 * 환수 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfClawbackReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPfClawbackRecon(PfClawbackReconVO vo) throws Exception;

	/**
	 * 환수 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfClawbackReconVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPfClawbackRecon(PfClawbackReconVO vo) throws Exception;

	/**
	 * 환수 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfClawbackReconVO
	 * @return void형
	 * @exception Exception
	 */
	void removePfClawbackRecon(PfClawbackReconVO vo) throws Exception;

	/**
	 * 환수 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfClawbackReconVO
	 * @return 조회한 환수 대사
	 * @exception Exception
	 */
	PfClawbackReconVO retrievePfClawbackRecon(PfClawbackReconVO vo) throws Exception;

	/**
	 * 환수 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환수 대사 목록
	 * @exception Exception
	 */
	List<?> retrievePfClawbackReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 환수 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환수 대사 총 갯수
	 * @exception
	 */
	int retrievePfClawbackReconListCnt(CmmDefaultVO searchVO);

}
