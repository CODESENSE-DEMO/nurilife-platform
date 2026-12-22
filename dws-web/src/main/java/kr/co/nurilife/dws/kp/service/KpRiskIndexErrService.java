package kr.co.nurilife.dws.kp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : KpRiskIndexErrService.java
 * @Description : 리스크지표 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.08     정수진         최초생성
 * @ 2019.08.09     오지은         CSR-2019-0135 상품 개정 반영
 * @ 2022.05.24     서준호         CSR-2022-0711 정렬순서 변경
 * @ 2023.09.13     신미경         CSR-2023-0692 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface KpRiskIndexErrService {

	/**
	 * 리스크지표 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpRiskIndexErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registKpRiskIndexErr(KpRiskIndexErrVO vo) throws Exception;

	/**
	 * 리스크지표 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpRiskIndexErrVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyKpRiskIndexErr(KpRiskIndexErrVO vo) throws Exception;

	/**
	 * 리스크지표 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpRiskIndexErrVO
	 * @return void형
	 * @exception Exception
	 */
	void removeKpRiskIndexErr(KpRiskIndexErrVO vo) throws Exception;

	/**
	 * 리스크지표 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpRiskIndexErrVO
	 * @return 조회한 리스크지표 오류
	 * @exception Exception
	 */
	KpRiskIndexErrVO retrieveKpRiskIndexErr(KpRiskIndexErrVO vo) throws Exception;

	/**
	 * 리스크지표 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 오류 목록
	 * @exception Exception
	 */
	List<?> retrieveKpRiskIndexErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 리스크지표 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 오류 총 갯수
	 * @exception
	 */
	int retrieveKpRiskIndexErrListCnt(CmmDefaultVO searchVO);

}
