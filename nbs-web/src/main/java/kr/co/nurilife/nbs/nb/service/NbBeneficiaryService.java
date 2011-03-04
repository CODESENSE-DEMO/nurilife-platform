package kr.co.nurilife.nbs.nb.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : NbBeneficiaryService.java
 * @Description : 수익자 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.23     오지은         최초생성
 * @ 2016.01.28     한승우         CSR-2016-0172 운영 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2011.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface NbBeneficiaryService {

	/**
	 * 수익자을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbBeneficiaryVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertNbBeneficiary(NbBeneficiaryVO vo) throws Exception;

	/**
	 * 수익자을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbBeneficiaryVO
	 * @return void형
	 * @exception Exception
	 */
	void updateNbBeneficiary(NbBeneficiaryVO vo) throws Exception;

	/**
	 * 수익자을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbBeneficiaryVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteNbBeneficiary(NbBeneficiaryVO vo) throws Exception;

	/**
	 * 수익자을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbBeneficiaryVO
	 * @return 조회한 수익자
	 * @exception Exception
	 */
	NbBeneficiaryVO selectNbBeneficiary(NbBeneficiaryVO vo) throws Exception;

	/**
	 * 수익자 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익자 목록
	 * @exception Exception
	 */
	List<?> selectNbBeneficiaryList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 수익자 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익자 총 갯수
	 * @exception
	 */
	int selectNbBeneficiaryListTotCnt(CmmDefaultVO searchVO);

}
