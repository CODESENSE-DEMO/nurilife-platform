package kr.co.nurilife.nbs.nb.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : NbRiderService.java
 * @Description : 청약특약 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.01     권혁진         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2011.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface NbRiderService {

	/**
	 * 청약특약을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbRiderVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertNbRider(NbRiderVO vo) throws Exception;

	/**
	 * 청약특약을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbRiderVO
	 * @return void형
	 * @exception Exception
	 */
	void updateNbRider(NbRiderVO vo) throws Exception;

	/**
	 * 청약특약을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbRiderVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteNbRider(NbRiderVO vo) throws Exception;

	/**
	 * 청약특약을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbRiderVO
	 * @return 조회한 청약특약
	 * @exception Exception
	 */
	NbRiderVO selectNbRider(NbRiderVO vo) throws Exception;

	/**
	 * 청약특약 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청약특약 목록
	 * @exception Exception
	 */
	List<?> selectNbRiderList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 청약특약 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청약특약 총 갯수
	 * @exception
	 */
	int selectNbRiderListTotCnt(CmmDefaultVO searchVO);

}
