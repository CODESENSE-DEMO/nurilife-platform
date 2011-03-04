package kr.co.nurilife.nbs.nb.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : NbInsuredService.java
 * @Description : 피보험자 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.22     황보람         최초생성
 * @ 2016.11.26     장혜린         CSR-2016-0750 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2011.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface NbInsuredService {

	/**
	 * 피보험자을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbInsuredVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertNbInsured(NbInsuredVO vo) throws Exception;

	/**
	 * 피보험자을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbInsuredVO
	 * @return void형
	 * @exception Exception
	 */
	void updateNbInsured(NbInsuredVO vo) throws Exception;

	/**
	 * 피보험자을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbInsuredVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteNbInsured(NbInsuredVO vo) throws Exception;

	/**
	 * 피보험자을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbInsuredVO
	 * @return 조회한 피보험자
	 * @exception Exception
	 */
	NbInsuredVO selectNbInsured(NbInsuredVO vo) throws Exception;

	/**
	 * 피보험자 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 피보험자 목록
	 * @exception Exception
	 */
	List<?> selectNbInsuredList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 피보험자 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 피보험자 총 갯수
	 * @exception
	 */
	int selectNbInsuredListTotCnt(CmmDefaultVO searchVO);

}
