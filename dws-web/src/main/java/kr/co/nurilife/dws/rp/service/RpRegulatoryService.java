package kr.co.nurilife.dws.rp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RpRegulatoryService.java
 * @Description : 감독보고 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.16     김성훈         최초생성
 * @ 2018.02.28     조은비         CSR-2018-0083 차세대 전환 대응
 * @ 2019.10.04     황보람         CSR-2019-0722 상품 개정 반영
 * @ 2023.07.18     이정민         CSR-2023-0074 컬럼 추가에 따른 수정
 * @ 2024.09.18     윤태식         CSR-2024-0339 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RpRegulatoryService {

	/**
	 * 감독보고을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpRegulatoryVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRpRegulatory(RpRegulatoryVO vo) throws Exception;

	/**
	 * 감독보고을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpRegulatoryVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRpRegulatory(RpRegulatoryVO vo) throws Exception;

	/**
	 * 감독보고을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpRegulatoryVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRpRegulatory(RpRegulatoryVO vo) throws Exception;

	/**
	 * 감독보고을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpRegulatoryVO
	 * @return 조회한 감독보고
	 * @exception Exception
	 */
	RpRegulatoryVO retrieveRpRegulatory(RpRegulatoryVO vo) throws Exception;

	/**
	 * 감독보고 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 목록
	 * @exception Exception
	 */
	List<?> retrieveRpRegulatoryList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 감독보고 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 총 갯수
	 * @exception
	 */
	int retrieveRpRegulatoryListCnt(CmmDefaultVO searchVO);

}
