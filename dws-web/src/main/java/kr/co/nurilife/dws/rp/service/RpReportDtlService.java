package kr.co.nurilife.dws.rp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RpReportDtlService.java
 * @Description : 정형보고서 상세 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.28     박지영         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RpReportDtlService {

	/**
	 * 정형보고서 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpReportDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRpReportDtl(RpReportDtlVO vo) throws Exception;

	/**
	 * 정형보고서 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpReportDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRpReportDtl(RpReportDtlVO vo) throws Exception;

	/**
	 * 정형보고서 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpReportDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRpReportDtl(RpReportDtlVO vo) throws Exception;

	/**
	 * 정형보고서 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpReportDtlVO
	 * @return 조회한 정형보고서 상세
	 * @exception Exception
	 */
	RpReportDtlVO retrieveRpReportDtl(RpReportDtlVO vo) throws Exception;

	/**
	 * 정형보고서 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 정형보고서 상세 목록
	 * @exception Exception
	 */
	List<?> retrieveRpReportDtlList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 정형보고서 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 정형보고서 상세 총 갯수
	 * @exception
	 */
	int retrieveRpReportDtlListCnt(CmmDefaultVO searchVO);

}
