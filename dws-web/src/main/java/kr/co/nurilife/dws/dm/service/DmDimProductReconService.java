package kr.co.nurilife.dws.dm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DmDimProductReconService.java
 * @Description : 상품차원 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.28     박지영         최초생성
 * @ 2018.06.02     신미경         CSR-2018-0222 화면 항목 변경
 * @ 2020.04.09     황보람         CSR-2020-0845 정렬순서 변경
 * @ 2020.11.12     김성훈         CSR-2020-0613 개인정보 마스킹 적용
 * @ 2024.10.04     정수진         CSR-2024-0744 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DmDimProductReconService {

	/**
	 * 상품차원 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimProductReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDmDimProductRecon(DmDimProductReconVO vo) throws Exception;

	/**
	 * 상품차원 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimProductReconVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDmDimProductRecon(DmDimProductReconVO vo) throws Exception;

	/**
	 * 상품차원 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimProductReconVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDmDimProductRecon(DmDimProductReconVO vo) throws Exception;

	/**
	 * 상품차원 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimProductReconVO
	 * @return 조회한 상품차원 대사
	 * @exception Exception
	 */
	DmDimProductReconVO retrieveDmDimProductRecon(DmDimProductReconVO vo) throws Exception;

	/**
	 * 상품차원 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품차원 대사 목록
	 * @exception Exception
	 */
	List<?> retrieveDmDimProductReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상품차원 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품차원 대사 총 갯수
	 * @exception
	 */
	int retrieveDmDimProductReconListCnt(CmmDefaultVO searchVO);

}
