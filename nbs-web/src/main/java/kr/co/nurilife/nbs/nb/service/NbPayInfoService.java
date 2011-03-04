package kr.co.nurilife.nbs.nb.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : NbPayInfoService.java
 * @Description : 초회보험료납입 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.14     임재현         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (임재현)
 * @since 2011.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface NbPayInfoService {

	/**
	 * 초회보험료납입을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbPayInfoVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertNbPayInfo(NbPayInfoVO vo) throws Exception;

	/**
	 * 초회보험료납입을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbPayInfoVO
	 * @return void형
	 * @exception Exception
	 */
	void updateNbPayInfo(NbPayInfoVO vo) throws Exception;

	/**
	 * 초회보험료납입을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbPayInfoVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteNbPayInfo(NbPayInfoVO vo) throws Exception;

	/**
	 * 초회보험료납입을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbPayInfoVO
	 * @return 조회한 초회보험료납입
	 * @exception Exception
	 */
	NbPayInfoVO selectNbPayInfo(NbPayInfoVO vo) throws Exception;

	/**
	 * 초회보험료납입 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 초회보험료납입 목록
	 * @exception Exception
	 */
	List<?> selectNbPayInfoList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 초회보험료납입 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 초회보험료납입 총 갯수
	 * @exception
	 */
	int selectNbPayInfoListTotCnt(CmmDefaultVO searchVO);

}
