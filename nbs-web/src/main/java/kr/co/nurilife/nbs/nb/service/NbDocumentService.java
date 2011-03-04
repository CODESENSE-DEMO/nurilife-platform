package kr.co.nurilife.nbs.nb.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : NbDocumentService.java
 * @Description : 구비서류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.07     장혜린         최초생성
 * @ 2021.05.08     강민호         CSR-2021-0063 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2011.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface NbDocumentService {

	/**
	 * 구비서류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbDocumentVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertNbDocument(NbDocumentVO vo) throws Exception;

	/**
	 * 구비서류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbDocumentVO
	 * @return void형
	 * @exception Exception
	 */
	void updateNbDocument(NbDocumentVO vo) throws Exception;

	/**
	 * 구비서류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbDocumentVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteNbDocument(NbDocumentVO vo) throws Exception;

	/**
	 * 구비서류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbDocumentVO
	 * @return 조회한 구비서류
	 * @exception Exception
	 */
	NbDocumentVO selectNbDocument(NbDocumentVO vo) throws Exception;

	/**
	 * 구비서류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 구비서류 목록
	 * @exception Exception
	 */
	List<?> selectNbDocumentList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 구비서류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 구비서류 총 갯수
	 * @exception
	 */
	int selectNbDocumentListTotCnt(CmmDefaultVO searchVO);

}
