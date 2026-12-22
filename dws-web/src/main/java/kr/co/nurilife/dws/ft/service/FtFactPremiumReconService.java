package kr.co.nurilife.dws.ft.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactPremiumReconService.java
 * @Description : 수입보험료팩트 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.05     윤태식         최초생성
 * @ 2022.10.09     신미경         CSR-2022-0680 상품 개정 반영
 * @ 2024.06.25     윤태식         CSR-2024-0176 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FtFactPremiumReconService {

	/**
	 * 수입보험료팩트 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactPremiumReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registFtFactPremiumRecon(FtFactPremiumReconVO vo) throws Exception;

	/**
	 * 수입보험료팩트 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactPremiumReconVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyFtFactPremiumRecon(FtFactPremiumReconVO vo) throws Exception;

	/**
	 * 수입보험료팩트 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactPremiumReconVO
	 * @return void형
	 * @exception Exception
	 */
	void removeFtFactPremiumRecon(FtFactPremiumReconVO vo) throws Exception;

	/**
	 * 수입보험료팩트 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactPremiumReconVO
	 * @return 조회한 수입보험료팩트 대사
	 * @exception Exception
	 */
	FtFactPremiumReconVO retrieveFtFactPremiumRecon(FtFactPremiumReconVO vo) throws Exception;

	/**
	 * 수입보험료팩트 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수입보험료팩트 대사 목록
	 * @exception Exception
	 */
	List<?> retrieveFtFactPremiumReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 수입보험료팩트 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수입보험료팩트 대사 총 갯수
	 * @exception
	 */
	int retrieveFtFactPremiumReconListCnt(CmmDefaultVO searchVO);

}
