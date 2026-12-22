package kr.co.nurilife.dws.gv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GvMetaColumnHistService.java
 * @Description : 컬럼메타 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     임재현         최초생성
 * @ 2020.08.27     서준호         CSR-2020-0535 검색조건 기본값 변경
 * @ 2022.09.27     이정민         CSR-2022-0377 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GvMetaColumnHistService {

	/**
	 * 컬럼메타 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GvMetaColumnHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registGvMetaColumnHist(GvMetaColumnHistVO vo) throws Exception;

	/**
	 * 컬럼메타 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GvMetaColumnHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyGvMetaColumnHist(GvMetaColumnHistVO vo) throws Exception;

	/**
	 * 컬럼메타 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GvMetaColumnHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeGvMetaColumnHist(GvMetaColumnHistVO vo) throws Exception;

	/**
	 * 컬럼메타 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvMetaColumnHistVO
	 * @return 조회한 컬럼메타 변경이력
	 * @exception Exception
	 */
	GvMetaColumnHistVO retrieveGvMetaColumnHist(GvMetaColumnHistVO vo) throws Exception;

	/**
	 * 컬럼메타 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 컬럼메타 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveGvMetaColumnHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 컬럼메타 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 컬럼메타 변경이력 총 갯수
	 * @exception
	 */
	int retrieveGvMetaColumnHistListCnt(CmmDefaultVO searchVO);

}
