package kr.co.nurilife.dws.dm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DmDimCustomerReconService.java
 * @Description : 고객차원 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     서준호         최초생성
 * @ 2022.06.10     한승우         CSR-2022-0126 권한 체크 추가
 * @ 2022.06.26     권혁진         CSR-2022-0143 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DmDimCustomerReconService {

	/**
	 * 고객차원 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimCustomerReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDmDimCustomerRecon(DmDimCustomerReconVO vo) throws Exception;

	/**
	 * 고객차원 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimCustomerReconVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDmDimCustomerRecon(DmDimCustomerReconVO vo) throws Exception;

	/**
	 * 고객차원 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimCustomerReconVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDmDimCustomerRecon(DmDimCustomerReconVO vo) throws Exception;

	/**
	 * 고객차원 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimCustomerReconVO
	 * @return 조회한 고객차원 대사
	 * @exception Exception
	 */
	DmDimCustomerReconVO retrieveDmDimCustomerRecon(DmDimCustomerReconVO vo) throws Exception;

	/**
	 * 고객차원 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객차원 대사 목록
	 * @exception Exception
	 */
	List<?> retrieveDmDimCustomerReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객차원 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객차원 대사 총 갯수
	 * @exception
	 */
	int retrieveDmDimCustomerReconListCnt(CmmDefaultVO searchVO);

}
