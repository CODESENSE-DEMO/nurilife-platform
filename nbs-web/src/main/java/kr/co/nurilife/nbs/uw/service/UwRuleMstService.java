package kr.co.nurilife.nbs.uw.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : UwRuleMstService.java
 * @Description : 심사룰마스터 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.23     최동욱         최초생성
 * @ 2016.01.13     황보람         CSR-2016-0640 예외처리 보완
 * @ 2023.06.28     황보람         CSR-2023-0421 권한 체크 추가
 * @ 2024.07.20     강민호         CSR-2024-0408 예외처리 보완
 * @ 2024.08.18     황보람         CSR-2024-0613 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2011.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface UwRuleMstService {

	/**
	 * 심사룰마스터을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwRuleMstVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertUwRuleMst(UwRuleMstVO vo) throws Exception;

	/**
	 * 심사룰마스터을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwRuleMstVO
	 * @return void형
	 * @exception Exception
	 */
	void updateUwRuleMst(UwRuleMstVO vo) throws Exception;

	/**
	 * 심사룰마스터을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwRuleMstVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteUwRuleMst(UwRuleMstVO vo) throws Exception;

	/**
	 * 심사룰마스터을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwRuleMstVO
	 * @return 조회한 심사룰마스터
	 * @exception Exception
	 */
	UwRuleMstVO selectUwRuleMst(UwRuleMstVO vo) throws Exception;

	/**
	 * 심사룰마스터 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사룰마스터 목록
	 * @exception Exception
	 */
	List<?> selectUwRuleMstList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 심사룰마스터 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사룰마스터 총 갯수
	 * @exception
	 */
	int selectUwRuleMstListTotCnt(CmmDefaultVO searchVO);

}
