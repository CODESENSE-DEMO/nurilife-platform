package kr.co.nurilife.nbs.pa.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaMaturityService.java
 * @Description : 만기 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.09     정수진         최초생성
 * @ 2020.06.18     권혁진         CSR-2020-0041 운영 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2016.05.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PaMaturityService {

	/**
	 * 만기을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaMaturityVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPaMaturity(PaMaturityVO vo) throws Exception;

	/**
	 * 만기을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaMaturityVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPaMaturity(PaMaturityVO vo) throws Exception;

	/**
	 * 만기을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaMaturityVO
	 * @return void형
	 * @exception Exception
	 */
	void removePaMaturity(PaMaturityVO vo) throws Exception;

	/**
	 * 만기을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaMaturityVO
	 * @return 조회한 만기
	 * @exception Exception
	 */
	PaMaturityVO retrievePaMaturity(PaMaturityVO vo) throws Exception;

	/**
	 * 만기 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 만기 목록
	 * @exception Exception
	 */
	List<?> retrievePaMaturityList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 만기 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 만기 총 갯수
	 * @exception
	 */
	int retrievePaMaturityListCnt(CmmDefaultVO searchVO);

}
