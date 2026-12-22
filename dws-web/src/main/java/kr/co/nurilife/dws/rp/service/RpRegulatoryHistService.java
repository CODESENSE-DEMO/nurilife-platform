package kr.co.nurilife.dws.rp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RpRegulatoryHistService.java
 * @Description : 감독보고 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.11     한승우         최초생성
 * @ 2021.05.21     정수진         CSR-2021-0083 신규 상품 대응
 * @ 2021.06.09     서준호         CSR-2021-0530 페이징 오류 수정
 * @ 2021.07.28     오지은         CSR-2021-0590 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RpRegulatoryHistService {

	/**
	 * 감독보고 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpRegulatoryHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRpRegulatoryHist(RpRegulatoryHistVO vo) throws Exception;

	/**
	 * 감독보고 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpRegulatoryHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRpRegulatoryHist(RpRegulatoryHistVO vo) throws Exception;

	/**
	 * 감독보고 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpRegulatoryHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRpRegulatoryHist(RpRegulatoryHistVO vo) throws Exception;

	/**
	 * 감독보고 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpRegulatoryHistVO
	 * @return 조회한 감독보고 변경이력
	 * @exception Exception
	 */
	RpRegulatoryHistVO retrieveRpRegulatoryHist(RpRegulatoryHistVO vo) throws Exception;

	/**
	 * 감독보고 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveRpRegulatoryHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 감독보고 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 변경이력 총 갯수
	 * @exception
	 */
	int retrieveRpRegulatoryHistListCnt(CmmDefaultVO searchVO);

}
