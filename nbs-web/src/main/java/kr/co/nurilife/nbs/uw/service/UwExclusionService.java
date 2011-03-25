package kr.co.nurilife.nbs.uw.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : UwExclusionService.java
 * @Description : 부담보 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.27     신미경         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2011.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface UwExclusionService {

	/**
	 * 부담보을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwExclusionVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertUwExclusion(UwExclusionVO vo) throws Exception;

	/**
	 * 부담보을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwExclusionVO
	 * @return void형
	 * @exception Exception
	 */
	void updateUwExclusion(UwExclusionVO vo) throws Exception;

	/**
	 * 부담보을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwExclusionVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteUwExclusion(UwExclusionVO vo) throws Exception;

	/**
	 * 부담보을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwExclusionVO
	 * @return 조회한 부담보
	 * @exception Exception
	 */
	UwExclusionVO selectUwExclusion(UwExclusionVO vo) throws Exception;

	/**
	 * 부담보 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부담보 목록
	 * @exception Exception
	 */
	List<?> selectUwExclusionList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 부담보 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부담보 총 갯수
	 * @exception
	 */
	int selectUwExclusionListTotCnt(CmmDefaultVO searchVO);

}
