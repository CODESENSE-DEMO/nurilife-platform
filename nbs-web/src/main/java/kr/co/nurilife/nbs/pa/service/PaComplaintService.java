package kr.co.nurilife.nbs.pa.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaComplaintService.java
 * @Description : 민원 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.28     조은비         최초생성
 * @ 2020.01.10     한승우         CSR-2020-0305 정렬순서 변경
 * @ 2022.10.28     황보람         CSR-2022-0459 검색조건 기본값 변경
 * @ 2023.01.02     서준호         CSR-2023-0154 조회조건 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (조은비)
 * @since 2016.05.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PaComplaintService {

	/**
	 * 민원을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaComplaintVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPaComplaint(PaComplaintVO vo) throws Exception;

	/**
	 * 민원을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaComplaintVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPaComplaint(PaComplaintVO vo) throws Exception;

	/**
	 * 민원을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaComplaintVO
	 * @return void형
	 * @exception Exception
	 */
	void removePaComplaint(PaComplaintVO vo) throws Exception;

	/**
	 * 민원을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaComplaintVO
	 * @return 조회한 민원
	 * @exception Exception
	 */
	PaComplaintVO retrievePaComplaint(PaComplaintVO vo) throws Exception;

	/**
	 * 민원 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 목록
	 * @exception Exception
	 */
	List<?> retrievePaComplaintList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 민원 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 총 갯수
	 * @exception
	 */
	int retrievePaComplaintListCnt(CmmDefaultVO searchVO);

}
