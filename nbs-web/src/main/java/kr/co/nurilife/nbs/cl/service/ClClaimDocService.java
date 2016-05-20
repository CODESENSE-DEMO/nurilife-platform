package kr.co.nurilife.nbs.cl.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : ClClaimDocService.java
 * @Description : 청구서류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.10     이정민         최초생성
 * @ 2017.04.28     한승우         CSR-2017-0021 검색조건 기본값 변경
 * @ 2017.09.01     황보람         CSR-2017-0035 정렬순서 변경
 * @ 2023.10.26     서준호         CSR-2023-0436 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (이정민)
 * @since 2016.05.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ClClaimDocService {

	/**
	 * 청구서류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ClClaimDocVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registClClaimDoc(ClClaimDocVO vo) throws Exception;

	/**
	 * 청구서류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ClClaimDocVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyClClaimDoc(ClClaimDocVO vo) throws Exception;

	/**
	 * 청구서류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ClClaimDocVO
	 * @return void형
	 * @exception Exception
	 */
	void removeClClaimDoc(ClClaimDocVO vo) throws Exception;

	/**
	 * 청구서류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ClClaimDocVO
	 * @return 조회한 청구서류
	 * @exception Exception
	 */
	ClClaimDocVO retrieveClClaimDoc(ClClaimDocVO vo) throws Exception;

	/**
	 * 청구서류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청구서류 목록
	 * @exception Exception
	 */
	List<?> retrieveClClaimDocList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 청구서류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청구서류 총 갯수
	 * @exception
	 */
	int retrieveClClaimDocListCnt(CmmDefaultVO searchVO);

}
