package kr.co.nurilife.dws.rp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RpReportAprvService.java
 * @Description : 정형보고서 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     박지영         최초생성
 * @ 2019.05.09     장혜린         CSR-2019-0447 불필요 로그 정리
 * @ 2021.05.10     이정민         CSR-2021-0741 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RpReportAprvService {

	/**
	 * 정형보고서 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpReportAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRpReportAprv(RpReportAprvVO vo) throws Exception;

	/**
	 * 정형보고서 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpReportAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRpReportAprv(RpReportAprvVO vo) throws Exception;

	/**
	 * 정형보고서 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpReportAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRpReportAprv(RpReportAprvVO vo) throws Exception;

	/**
	 * 정형보고서 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpReportAprvVO
	 * @return 조회한 정형보고서 결재
	 * @exception Exception
	 */
	RpReportAprvVO retrieveRpReportAprv(RpReportAprvVO vo) throws Exception;

	/**
	 * 정형보고서 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 정형보고서 결재 목록
	 * @exception Exception
	 */
	List<?> retrieveRpReportAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 정형보고서 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 정형보고서 결재 총 갯수
	 * @exception
	 */
	int retrieveRpReportAprvListCnt(CmmDefaultVO searchVO);

}
