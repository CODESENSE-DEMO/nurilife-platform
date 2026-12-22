package kr.co.nurilife.dws.kp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : KpRiskIndexService.java
 * @Description : 리스크지표 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     장혜린         최초생성
 * @ 2021.02.27     임재현         CSR-2021-0290 검색조건 기본값 변경
 * @ 2021.04.25     임재현         CSR-2021-0158 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface KpRiskIndexService {

	/**
	 * 리스크지표을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpRiskIndexVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registKpRiskIndex(KpRiskIndexVO vo) throws Exception;

	/**
	 * 리스크지표을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpRiskIndexVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyKpRiskIndex(KpRiskIndexVO vo) throws Exception;

	/**
	 * 리스크지표을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpRiskIndexVO
	 * @return void형
	 * @exception Exception
	 */
	void removeKpRiskIndex(KpRiskIndexVO vo) throws Exception;

	/**
	 * 리스크지표을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpRiskIndexVO
	 * @return 조회한 리스크지표
	 * @exception Exception
	 */
	KpRiskIndexVO retrieveKpRiskIndex(KpRiskIndexVO vo) throws Exception;

	/**
	 * 리스크지표 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 목록
	 * @exception Exception
	 */
	List<?> retrieveKpRiskIndexList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 리스크지표 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 총 갯수
	 * @exception
	 */
	int retrieveKpRiskIndexListCnt(CmmDefaultVO searchVO);

}
