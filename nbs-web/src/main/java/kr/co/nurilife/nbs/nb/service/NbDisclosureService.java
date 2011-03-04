package kr.co.nurilife.nbs.nb.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : NbDisclosureService.java
 * @Description : 고지사항 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.19     이정민         최초생성
 * @ 2017.05.20     김성훈         CSR-2017-0570 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 신계약시스템 구축 TF (이정민)
 * @since 2011.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface NbDisclosureService {

	/**
	 * 고지사항을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbDisclosureVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertNbDisclosure(NbDisclosureVO vo) throws Exception;

	/**
	 * 고지사항을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbDisclosureVO
	 * @return void형
	 * @exception Exception
	 */
	void updateNbDisclosure(NbDisclosureVO vo) throws Exception;

	/**
	 * 고지사항을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbDisclosureVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteNbDisclosure(NbDisclosureVO vo) throws Exception;

	/**
	 * 고지사항을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbDisclosureVO
	 * @return 조회한 고지사항
	 * @exception Exception
	 */
	NbDisclosureVO selectNbDisclosure(NbDisclosureVO vo) throws Exception;

	/**
	 * 고지사항 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고지사항 목록
	 * @exception Exception
	 */
	List<?> selectNbDisclosureList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고지사항 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고지사항 총 갯수
	 * @exception
	 */
	int selectNbDisclosureListTotCnt(CmmDefaultVO searchVO);

}
