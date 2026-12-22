package kr.co.nurilife.dws.rp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RpReportService.java
 * @Description : 정형보고서 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     김성훈         최초생성
 * @ 2020.09.03     장혜린         CSR-2020-0374 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RpReportService {

	/**
	 * 정형보고서을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpReportVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRpReport(RpReportVO vo) throws Exception;

	/**
	 * 정형보고서을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpReportVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRpReport(RpReportVO vo) throws Exception;

	/**
	 * 정형보고서을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpReportVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRpReport(RpReportVO vo) throws Exception;

	/**
	 * 정형보고서을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpReportVO
	 * @return 조회한 정형보고서
	 * @exception Exception
	 */
	RpReportVO retrieveRpReport(RpReportVO vo) throws Exception;

	/**
	 * 정형보고서 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 정형보고서 목록
	 * @exception Exception
	 */
	List<?> retrieveRpReportList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 정형보고서 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 정형보고서 총 갯수
	 * @exception
	 */
	int retrieveRpReportListCnt(CmmDefaultVO searchVO);

}
