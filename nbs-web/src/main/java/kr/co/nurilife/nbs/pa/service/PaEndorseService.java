package kr.co.nurilife.nbs.pa.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaEndorseService.java
 * @Description : 배서 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.07     임재현         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (임재현)
 * @since 2016.05.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PaEndorseService {

	/**
	 * 배서을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaEndorseVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPaEndorse(PaEndorseVO vo) throws Exception;

	/**
	 * 배서을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaEndorseVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPaEndorse(PaEndorseVO vo) throws Exception;

	/**
	 * 배서을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaEndorseVO
	 * @return void형
	 * @exception Exception
	 */
	void removePaEndorse(PaEndorseVO vo) throws Exception;

	/**
	 * 배서을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaEndorseVO
	 * @return 조회한 배서
	 * @exception Exception
	 */
	PaEndorseVO retrievePaEndorse(PaEndorseVO vo) throws Exception;

	/**
	 * 배서 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배서 목록
	 * @exception Exception
	 */
	List<?> retrievePaEndorseList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 배서 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배서 총 갯수
	 * @exception
	 */
	int retrievePaEndorseListCnt(CmmDefaultVO searchVO);

}
