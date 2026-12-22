package kr.co.nurilife.dws.st.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : StSourceFileHistService.java
 * @Description : 원천파일 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.09     윤태식         최초생성
 * @ 2022.11.16     임재현         CSR-2022-0500 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface StSourceFileHistService {

	/**
	 * 원천파일 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StSourceFileHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registStSourceFileHist(StSourceFileHistVO vo) throws Exception;

	/**
	 * 원천파일 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StSourceFileHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyStSourceFileHist(StSourceFileHistVO vo) throws Exception;

	/**
	 * 원천파일 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StSourceFileHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeStSourceFileHist(StSourceFileHistVO vo) throws Exception;

	/**
	 * 원천파일 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StSourceFileHistVO
	 * @return 조회한 원천파일 변경이력
	 * @exception Exception
	 */
	StSourceFileHistVO retrieveStSourceFileHist(StSourceFileHistVO vo) throws Exception;

	/**
	 * 원천파일 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveStSourceFileHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 원천파일 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 변경이력 총 갯수
	 * @exception
	 */
	int retrieveStSourceFileHistListCnt(CmmDefaultVO searchVO);

}
