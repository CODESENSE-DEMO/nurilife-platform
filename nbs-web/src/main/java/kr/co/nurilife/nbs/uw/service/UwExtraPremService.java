package kr.co.nurilife.nbs.uw.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : UwExtraPremService.java
 * @Description : 할증 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.22     장혜린         최초생성
 * @ 2018.02.17     한승우         CSR-2018-0492 권한 체크 추가
 * @ 2020.06.23     최동욱         CSR-2020-0288 컬럼 추가에 따른 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2011.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface UwExtraPremService {

	/**
	 * 할증을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwExtraPremVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertUwExtraPrem(UwExtraPremVO vo) throws Exception;

	/**
	 * 할증을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwExtraPremVO
	 * @return void형
	 * @exception Exception
	 */
	void updateUwExtraPrem(UwExtraPremVO vo) throws Exception;

	/**
	 * 할증을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwExtraPremVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteUwExtraPrem(UwExtraPremVO vo) throws Exception;

	/**
	 * 할증을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwExtraPremVO
	 * @return 조회한 할증
	 * @exception Exception
	 */
	UwExtraPremVO selectUwExtraPrem(UwExtraPremVO vo) throws Exception;

	/**
	 * 할증 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 할증 목록
	 * @exception Exception
	 */
	List<?> selectUwExtraPremList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 할증 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 할증 총 갯수
	 * @exception
	 */
	int selectUwExtraPremListTotCnt(CmmDefaultVO searchVO);

}
