package kr.co.nurilife.dws.rp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RpRegulatoryErrService.java
 * @Description : 감독보고 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.16     서준호         최초생성
 * @ 2018.06.18     권혁진         CSR-2018-0850 금감원 지적사항 반영
 * @ 2022.08.05     윤태식         CSR-2022-0014 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RpRegulatoryErrService {

	/**
	 * 감독보고 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpRegulatoryErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRpRegulatoryErr(RpRegulatoryErrVO vo) throws Exception;

	/**
	 * 감독보고 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpRegulatoryErrVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRpRegulatoryErr(RpRegulatoryErrVO vo) throws Exception;

	/**
	 * 감독보고 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpRegulatoryErrVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRpRegulatoryErr(RpRegulatoryErrVO vo) throws Exception;

	/**
	 * 감독보고 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpRegulatoryErrVO
	 * @return 조회한 감독보고 오류
	 * @exception Exception
	 */
	RpRegulatoryErrVO retrieveRpRegulatoryErr(RpRegulatoryErrVO vo) throws Exception;

	/**
	 * 감독보고 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 오류 목록
	 * @exception Exception
	 */
	List<?> retrieveRpRegulatoryErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 감독보고 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 오류 총 갯수
	 * @exception
	 */
	int retrieveRpRegulatoryErrListCnt(CmmDefaultVO searchVO);

}
