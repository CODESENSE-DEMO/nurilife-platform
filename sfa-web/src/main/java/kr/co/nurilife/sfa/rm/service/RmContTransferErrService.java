package kr.co.nurilife.sfa.rm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RmContTransferErrService.java
 * @Description : 계약이관 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     황보람         최초생성
 * @ 2016.08.01     한승우         CSR-2016-0302 개인정보 마스킹 적용
 * @ 2020.05.14     임재현         CSR-2020-0565 조회조건 추가
 * @ 2021.10.10     박지영         CSR-2021-0737 상품 개정 반영
 * @ 2024.11.20     황보람         CSR-2024-0829 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RmContTransferErrService {

	/**
	 * 계약이관 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmContTransferErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRmContTransferErr(RmContTransferErrVO vo) throws Exception;

	/**
	 * 계약이관 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmContTransferErrVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRmContTransferErr(RmContTransferErrVO vo) throws Exception;

	/**
	 * 계약이관 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmContTransferErrVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRmContTransferErr(RmContTransferErrVO vo) throws Exception;

	/**
	 * 계약이관 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmContTransferErrVO
	 * @return 조회한 계약이관 오류
	 * @exception Exception
	 */
	RmContTransferErrVO retrieveRmContTransferErr(RmContTransferErrVO vo) throws Exception;

	/**
	 * 계약이관 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 오류 목록
	 * @exception Exception
	 */
	List<?> retrieveRmContTransferErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계약이관 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 오류 총 갯수
	 * @exception
	 */
	int retrieveRmContTransferErrListCnt(CmmDefaultVO searchVO);

}
