package kr.co.nurilife.fis.rs.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RsIbnrReconService.java
 * @Description : 미보고발생손해액 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     권혁진         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RsIbnrReconService {

	/**
	 * 미보고발생손해액 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsIbnrReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertRsIbnrRecon(RsIbnrReconVO vo) throws Exception;

	/**
	 * 미보고발생손해액 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsIbnrReconVO
	 * @return void형
	 * @exception Exception
	 */
	void updateRsIbnrRecon(RsIbnrReconVO vo) throws Exception;

	/**
	 * 미보고발생손해액 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsIbnrReconVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteRsIbnrRecon(RsIbnrReconVO vo) throws Exception;

	/**
	 * 미보고발생손해액 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrReconVO
	 * @return 조회한 미보고발생손해액 대사
	 * @exception Exception
	 */
	RsIbnrReconVO selectRsIbnrRecon(RsIbnrReconVO vo) throws Exception;

	/**
	 * 미보고발생손해액 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 대사 목록
	 * @exception Exception
	 */
	List<?> selectRsIbnrReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 미보고발생손해액 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 대사 총 갯수
	 * @exception
	 */
	int selectRsIbnrReconListTotCnt(CmmDefaultVO searchVO);

}
