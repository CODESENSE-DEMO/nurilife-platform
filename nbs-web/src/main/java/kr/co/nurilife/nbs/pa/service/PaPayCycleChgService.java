package kr.co.nurilife.nbs.pa.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaPayCycleChgService.java
 * @Description : 납입주기변경 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.18     윤태식         최초생성
 * @ 2018.09.08     강민호         CSR-2018-0597 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2016.05.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PaPayCycleChgService {

	/**
	 * 납입주기변경을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaPayCycleChgVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPaPayCycleChg(PaPayCycleChgVO vo) throws Exception;

	/**
	 * 납입주기변경을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaPayCycleChgVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPaPayCycleChg(PaPayCycleChgVO vo) throws Exception;

	/**
	 * 납입주기변경을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaPayCycleChgVO
	 * @return void형
	 * @exception Exception
	 */
	void removePaPayCycleChg(PaPayCycleChgVO vo) throws Exception;

	/**
	 * 납입주기변경을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaPayCycleChgVO
	 * @return 조회한 납입주기변경
	 * @exception Exception
	 */
	PaPayCycleChgVO retrievePaPayCycleChg(PaPayCycleChgVO vo) throws Exception;

	/**
	 * 납입주기변경 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 납입주기변경 목록
	 * @exception Exception
	 */
	List<?> retrievePaPayCycleChgList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 납입주기변경 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 납입주기변경 총 갯수
	 * @exception
	 */
	int retrievePaPayCycleChgListCnt(CmmDefaultVO searchVO);

}
