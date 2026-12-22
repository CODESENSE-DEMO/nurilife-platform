package kr.co.nurilife.dws.gv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GvAccessGrantHistService.java
 * @Description : 데이터권한 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.11     장혜린         최초생성
 * @ 2023.09.11     임재현         CSR-2023-0003 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GvAccessGrantHistService {

	/**
	 * 데이터권한 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GvAccessGrantHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registGvAccessGrantHist(GvAccessGrantHistVO vo) throws Exception;

	/**
	 * 데이터권한 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GvAccessGrantHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyGvAccessGrantHist(GvAccessGrantHistVO vo) throws Exception;

	/**
	 * 데이터권한 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GvAccessGrantHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeGvAccessGrantHist(GvAccessGrantHistVO vo) throws Exception;

	/**
	 * 데이터권한 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvAccessGrantHistVO
	 * @return 조회한 데이터권한 변경이력
	 * @exception Exception
	 */
	GvAccessGrantHistVO retrieveGvAccessGrantHist(GvAccessGrantHistVO vo) throws Exception;

	/**
	 * 데이터권한 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 데이터권한 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveGvAccessGrantHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 데이터권한 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 데이터권한 변경이력 총 갯수
	 * @exception
	 */
	int retrieveGvAccessGrantHistListCnt(CmmDefaultVO searchVO);

}
