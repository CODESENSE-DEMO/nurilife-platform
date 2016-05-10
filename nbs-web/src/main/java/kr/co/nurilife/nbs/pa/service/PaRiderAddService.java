package kr.co.nurilife.nbs.pa.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaRiderAddService.java
 * @Description : 특약중도부가 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.14     조은비         최초생성
 * @ 2024.07.22     윤태식         CSR-2024-0442 신규 상품 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (조은비)
 * @since 2016.05.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PaRiderAddService {

	/**
	 * 특약중도부가을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaRiderAddVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPaRiderAdd(PaRiderAddVO vo) throws Exception;

	/**
	 * 특약중도부가을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaRiderAddVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPaRiderAdd(PaRiderAddVO vo) throws Exception;

	/**
	 * 특약중도부가을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaRiderAddVO
	 * @return void형
	 * @exception Exception
	 */
	void removePaRiderAdd(PaRiderAddVO vo) throws Exception;

	/**
	 * 특약중도부가을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaRiderAddVO
	 * @return 조회한 특약중도부가
	 * @exception Exception
	 */
	PaRiderAddVO retrievePaRiderAdd(PaRiderAddVO vo) throws Exception;

	/**
	 * 특약중도부가 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 특약중도부가 목록
	 * @exception Exception
	 */
	List<?> retrievePaRiderAddList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 특약중도부가 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 특약중도부가 총 갯수
	 * @exception
	 */
	int retrievePaRiderAddListCnt(CmmDefaultVO searchVO);

}
