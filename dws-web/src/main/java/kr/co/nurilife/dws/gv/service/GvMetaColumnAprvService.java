package kr.co.nurilife.dws.gv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GvMetaColumnAprvService.java
 * @Description : 컬럼메타 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.02     오지은         최초생성
 * @ 2022.12.12     최동욱         CSR-2022-0482 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GvMetaColumnAprvService {

	/**
	 * 컬럼메타 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GvMetaColumnAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registGvMetaColumnAprv(GvMetaColumnAprvVO vo) throws Exception;

	/**
	 * 컬럼메타 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GvMetaColumnAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyGvMetaColumnAprv(GvMetaColumnAprvVO vo) throws Exception;

	/**
	 * 컬럼메타 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GvMetaColumnAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void removeGvMetaColumnAprv(GvMetaColumnAprvVO vo) throws Exception;

	/**
	 * 컬럼메타 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvMetaColumnAprvVO
	 * @return 조회한 컬럼메타 결재
	 * @exception Exception
	 */
	GvMetaColumnAprvVO retrieveGvMetaColumnAprv(GvMetaColumnAprvVO vo) throws Exception;

	/**
	 * 컬럼메타 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 컬럼메타 결재 목록
	 * @exception Exception
	 */
	List<?> retrieveGvMetaColumnAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 컬럼메타 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 컬럼메타 결재 총 갯수
	 * @exception
	 */
	int retrieveGvMetaColumnAprvListCnt(CmmDefaultVO searchVO);

}
