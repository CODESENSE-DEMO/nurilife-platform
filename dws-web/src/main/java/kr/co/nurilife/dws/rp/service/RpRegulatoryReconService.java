package kr.co.nurilife.dws.rp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RpRegulatoryReconService.java
 * @Description : 감독보고 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.25     이정민         최초생성
 * @ 2021.10.07     최동욱         CSR-2021-0824 개인정보 마스킹 적용
 * @ 2021.11.05     윤태식         CSR-2021-0868 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RpRegulatoryReconService {

	/**
	 * 감독보고 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpRegulatoryReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRpRegulatoryRecon(RpRegulatoryReconVO vo) throws Exception;

	/**
	 * 감독보고 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpRegulatoryReconVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRpRegulatoryRecon(RpRegulatoryReconVO vo) throws Exception;

	/**
	 * 감독보고 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpRegulatoryReconVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRpRegulatoryRecon(RpRegulatoryReconVO vo) throws Exception;

	/**
	 * 감독보고 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpRegulatoryReconVO
	 * @return 조회한 감독보고 대사
	 * @exception Exception
	 */
	RpRegulatoryReconVO retrieveRpRegulatoryRecon(RpRegulatoryReconVO vo) throws Exception;

	/**
	 * 감독보고 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 대사 목록
	 * @exception Exception
	 */
	List<?> retrieveRpRegulatoryReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 감독보고 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 대사 총 갯수
	 * @exception
	 */
	int retrieveRpRegulatoryReconListCnt(CmmDefaultVO searchVO);

}
