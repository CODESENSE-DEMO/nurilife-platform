package kr.co.nurilife.nbs.pa.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaAnnuityService.java
 * @Description : 연금지급 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.19     신미경         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2016.05.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PaAnnuityService {

	/**
	 * 연금지급을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaAnnuityVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPaAnnuity(PaAnnuityVO vo) throws Exception;

	/**
	 * 연금지급을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaAnnuityVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPaAnnuity(PaAnnuityVO vo) throws Exception;

	/**
	 * 연금지급을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaAnnuityVO
	 * @return void형
	 * @exception Exception
	 */
	void removePaAnnuity(PaAnnuityVO vo) throws Exception;

	/**
	 * 연금지급을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaAnnuityVO
	 * @return 조회한 연금지급
	 * @exception Exception
	 */
	PaAnnuityVO retrievePaAnnuity(PaAnnuityVO vo) throws Exception;

	/**
	 * 연금지급 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 연금지급 목록
	 * @exception Exception
	 */
	List<?> retrievePaAnnuityList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 연금지급 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 연금지급 총 갯수
	 * @exception
	 */
	int retrievePaAnnuityListCnt(CmmDefaultVO searchVO);

}
