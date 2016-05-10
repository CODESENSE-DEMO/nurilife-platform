package kr.co.nurilife.nbs.pa.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaBenefChgService.java
 * @Description : 수익자변경 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.14     한승우         최초생성
 * @ 2020.02.23     정수진         CSR-2020-0682 예외처리 보완
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2016.05.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PaBenefChgService {

	/**
	 * 수익자변경을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaBenefChgVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPaBenefChg(PaBenefChgVO vo) throws Exception;

	/**
	 * 수익자변경을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaBenefChgVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPaBenefChg(PaBenefChgVO vo) throws Exception;

	/**
	 * 수익자변경을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaBenefChgVO
	 * @return void형
	 * @exception Exception
	 */
	void removePaBenefChg(PaBenefChgVO vo) throws Exception;

	/**
	 * 수익자변경을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaBenefChgVO
	 * @return 조회한 수익자변경
	 * @exception Exception
	 */
	PaBenefChgVO retrievePaBenefChg(PaBenefChgVO vo) throws Exception;

	/**
	 * 수익자변경 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익자변경 목록
	 * @exception Exception
	 */
	List<?> retrievePaBenefChgList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 수익자변경 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익자변경 총 갯수
	 * @exception
	 */
	int retrievePaBenefChgListCnt(CmmDefaultVO searchVO);

}
