package kr.co.nurilife.dws.rp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RpReportAtchService.java
 * @Description : 정형보고서 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.15     권혁진         최초생성
 * @ 2019.01.12     신미경         CSR-2019-0184 금감원 지적사항 반영
 * @ 2020.09.07     서준호         CSR-2020-0900 성능 개선(인덱스 힌트 추가)
 * @ 2024.05.07     강민호         CSR-2024-0233 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RpReportAtchService {

	/**
	 * 정형보고서 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpReportAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRpReportAtch(RpReportAtchVO vo) throws Exception;

	/**
	 * 정형보고서 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpReportAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRpReportAtch(RpReportAtchVO vo) throws Exception;

	/**
	 * 정형보고서 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpReportAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRpReportAtch(RpReportAtchVO vo) throws Exception;

	/**
	 * 정형보고서 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpReportAtchVO
	 * @return 조회한 정형보고서 첨부
	 * @exception Exception
	 */
	RpReportAtchVO retrieveRpReportAtch(RpReportAtchVO vo) throws Exception;

	/**
	 * 정형보고서 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 정형보고서 첨부 목록
	 * @exception Exception
	 */
	List<?> retrieveRpReportAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 정형보고서 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 정형보고서 첨부 총 갯수
	 * @exception
	 */
	int retrieveRpReportAtchListCnt(CmmDefaultVO searchVO);

}
