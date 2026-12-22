package kr.co.nurilife.dws.gv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GvMetaColumnService.java
 * @Description : 컬럼메타 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.16     김성훈         최초생성
 * @ 2018.08.10     임재현         CSR-2018-0804 개인정보 마스킹 적용
 * @ 2020.08.14     김성훈         CSR-2020-0159 조회조건 추가
 * @ 2021.10.28     최동욱         CSR-2021-0695 정렬순서 변경
 * @ 2022.07.19     강민호         CSR-2022-0536 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GvMetaColumnService {

	/**
	 * 컬럼메타을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GvMetaColumnVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registGvMetaColumn(GvMetaColumnVO vo) throws Exception;

	/**
	 * 컬럼메타을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GvMetaColumnVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyGvMetaColumn(GvMetaColumnVO vo) throws Exception;

	/**
	 * 컬럼메타을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GvMetaColumnVO
	 * @return void형
	 * @exception Exception
	 */
	void removeGvMetaColumn(GvMetaColumnVO vo) throws Exception;

	/**
	 * 컬럼메타을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvMetaColumnVO
	 * @return 조회한 컬럼메타
	 * @exception Exception
	 */
	GvMetaColumnVO retrieveGvMetaColumn(GvMetaColumnVO vo) throws Exception;

	/**
	 * 컬럼메타 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 컬럼메타 목록
	 * @exception Exception
	 */
	List<?> retrieveGvMetaColumnList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 컬럼메타 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 컬럼메타 총 갯수
	 * @exception
	 */
	int retrieveGvMetaColumnListCnt(CmmDefaultVO searchVO);

}
