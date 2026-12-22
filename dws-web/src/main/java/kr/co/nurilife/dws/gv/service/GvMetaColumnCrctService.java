package kr.co.nurilife.dws.gv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GvMetaColumnCrctService.java
 * @Description : 컬럼메타 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.14     이정민         최초생성
 * @ 2019.12.03     장혜린         CSR-2019-0275 신규 상품 대응
 * @ 2020.10.23     오지은         CSR-2020-0583 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GvMetaColumnCrctService {

	/**
	 * 컬럼메타 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GvMetaColumnCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registGvMetaColumnCrct(GvMetaColumnCrctVO vo) throws Exception;

	/**
	 * 컬럼메타 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GvMetaColumnCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyGvMetaColumnCrct(GvMetaColumnCrctVO vo) throws Exception;

	/**
	 * 컬럼메타 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GvMetaColumnCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void removeGvMetaColumnCrct(GvMetaColumnCrctVO vo) throws Exception;

	/**
	 * 컬럼메타 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvMetaColumnCrctVO
	 * @return 조회한 컬럼메타 정정
	 * @exception Exception
	 */
	GvMetaColumnCrctVO retrieveGvMetaColumnCrct(GvMetaColumnCrctVO vo) throws Exception;

	/**
	 * 컬럼메타 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 컬럼메타 정정 목록
	 * @exception Exception
	 */
	List<?> retrieveGvMetaColumnCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 컬럼메타 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 컬럼메타 정정 총 갯수
	 * @exception
	 */
	int retrieveGvMetaColumnCrctListCnt(CmmDefaultVO searchVO);

}
