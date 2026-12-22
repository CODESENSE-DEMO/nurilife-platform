package kr.co.nurilife.dws.gv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GvAccessGrantTrgtService.java
 * @Description : 데이터권한 처리대상 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     정수진         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GvAccessGrantTrgtService {

	/**
	 * 데이터권한 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GvAccessGrantTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registGvAccessGrantTrgt(GvAccessGrantTrgtVO vo) throws Exception;

	/**
	 * 데이터권한 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GvAccessGrantTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyGvAccessGrantTrgt(GvAccessGrantTrgtVO vo) throws Exception;

	/**
	 * 데이터권한 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GvAccessGrantTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void removeGvAccessGrantTrgt(GvAccessGrantTrgtVO vo) throws Exception;

	/**
	 * 데이터권한 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvAccessGrantTrgtVO
	 * @return 조회한 데이터권한 처리대상
	 * @exception Exception
	 */
	GvAccessGrantTrgtVO retrieveGvAccessGrantTrgt(GvAccessGrantTrgtVO vo) throws Exception;

	/**
	 * 데이터권한 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 데이터권한 처리대상 목록
	 * @exception Exception
	 */
	List<?> retrieveGvAccessGrantTrgtList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 데이터권한 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 데이터권한 처리대상 총 갯수
	 * @exception
	 */
	int retrieveGvAccessGrantTrgtListCnt(CmmDefaultVO searchVO);

}
