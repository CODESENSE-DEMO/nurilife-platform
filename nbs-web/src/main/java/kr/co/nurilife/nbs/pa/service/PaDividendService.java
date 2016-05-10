package kr.co.nurilife.nbs.pa.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaDividendService.java
 * @Description : 배당 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.15     강민호         최초생성
 * @ 2018.04.04     강민호         CSR-2018-0679 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2016.05.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PaDividendService {

	/**
	 * 배당을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaDividendVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPaDividend(PaDividendVO vo) throws Exception;

	/**
	 * 배당을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaDividendVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPaDividend(PaDividendVO vo) throws Exception;

	/**
	 * 배당을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaDividendVO
	 * @return void형
	 * @exception Exception
	 */
	void removePaDividend(PaDividendVO vo) throws Exception;

	/**
	 * 배당을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaDividendVO
	 * @return 조회한 배당
	 * @exception Exception
	 */
	PaDividendVO retrievePaDividend(PaDividendVO vo) throws Exception;

	/**
	 * 배당 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배당 목록
	 * @exception Exception
	 */
	List<?> retrievePaDividendList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 배당 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배당 총 갯수
	 * @exception
	 */
	int retrievePaDividendListCnt(CmmDefaultVO searchVO);

}
