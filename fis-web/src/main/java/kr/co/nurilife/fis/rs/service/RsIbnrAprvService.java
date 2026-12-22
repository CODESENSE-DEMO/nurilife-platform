package kr.co.nurilife.fis.rs.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RsIbnrAprvService.java
 * @Description : 미보고발생손해액 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     이정민         최초생성
 * @ 2018.02.24     윤태식         CSR-2018-0443 권한 체크 추가
 * @ 2023.05.24     정수진         CSR-2023-0810 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RsIbnrAprvService {

	/**
	 * 미보고발생손해액 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsIbnrAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertRsIbnrAprv(RsIbnrAprvVO vo) throws Exception;

	/**
	 * 미보고발생손해액 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsIbnrAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void updateRsIbnrAprv(RsIbnrAprvVO vo) throws Exception;

	/**
	 * 미보고발생손해액 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsIbnrAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteRsIbnrAprv(RsIbnrAprvVO vo) throws Exception;

	/**
	 * 미보고발생손해액 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrAprvVO
	 * @return 조회한 미보고발생손해액 결재
	 * @exception Exception
	 */
	RsIbnrAprvVO selectRsIbnrAprv(RsIbnrAprvVO vo) throws Exception;

	/**
	 * 미보고발생손해액 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 결재 목록
	 * @exception Exception
	 */
	List<?> selectRsIbnrAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 미보고발생손해액 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 결재 총 갯수
	 * @exception
	 */
	int selectRsIbnrAprvListTotCnt(CmmDefaultVO searchVO);

}
