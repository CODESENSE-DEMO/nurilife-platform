package kr.co.nurilife.sfa.pf.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfCommissionHistService.java
 * @Description : 모집수수료 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     신미경         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PfCommissionHistService {

	/**
	 * 모집수수료 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfCommissionHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPfCommissionHist(PfCommissionHistVO vo) throws Exception;

	/**
	 * 모집수수료 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfCommissionHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPfCommissionHist(PfCommissionHistVO vo) throws Exception;

	/**
	 * 모집수수료 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfCommissionHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removePfCommissionHist(PfCommissionHistVO vo) throws Exception;

	/**
	 * 모집수수료 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfCommissionHistVO
	 * @return 조회한 모집수수료 변경이력
	 * @exception Exception
	 */
	PfCommissionHistVO retrievePfCommissionHist(PfCommissionHistVO vo) throws Exception;

	/**
	 * 모집수수료 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집수수료 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrievePfCommissionHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 모집수수료 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집수수료 변경이력 총 갯수
	 * @exception
	 */
	int retrievePfCommissionHistListCnt(CmmDefaultVO searchVO);

}
