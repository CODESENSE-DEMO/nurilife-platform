package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbInCallDaySumService.java
 * @Description : 인바운드콜 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.15     박지영         최초생성
 * @ 2020.03.16     권혁진         CSR-2020-0397 정렬순서 변경
 * @ 2020.04.01     황보람         CSR-2020-0225 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbInCallDaySumService {

	/**
	 * 인바운드콜 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbInCallDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCbInCallDaySum(CbInCallDaySumVO vo) throws Exception;

	/**
	 * 인바운드콜 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbInCallDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCbInCallDaySum(CbInCallDaySumVO vo) throws Exception;

	/**
	 * 인바운드콜 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbInCallDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCbInCallDaySum(CbInCallDaySumVO vo) throws Exception;

	/**
	 * 인바운드콜 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallDaySumVO
	 * @return 조회한 인바운드콜 일집계
	 * @exception Exception
	 */
	CbInCallDaySumVO selectCbInCallDaySum(CbInCallDaySumVO vo) throws Exception;

	/**
	 * 인바운드콜 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 일집계 목록
	 * @exception Exception
	 */
	List<?> selectCbInCallDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 인바운드콜 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 일집계 총 갯수
	 * @exception
	 */
	int selectCbInCallDaySumListTotCnt(CmmDefaultVO searchVO);

}
