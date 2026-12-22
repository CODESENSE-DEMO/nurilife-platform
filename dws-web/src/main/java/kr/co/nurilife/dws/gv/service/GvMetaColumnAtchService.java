package kr.co.nurilife.dws.gv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GvMetaColumnAtchService.java
 * @Description : 컬럼메타 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     박지영         최초생성
 * @ 2020.04.16     서준호         CSR-2020-0896 성능 개선(인덱스 힌트 추가)
 * @ 2022.01.16     한승우         CSR-2022-0433 조회조건 추가
 * @ 2022.07.04     최동욱         CSR-2022-0440 검색조건 기본값 변경
 * @ 2024.10.11     이정민         CSR-2024-0484 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GvMetaColumnAtchService {

	/**
	 * 컬럼메타 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GvMetaColumnAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registGvMetaColumnAtch(GvMetaColumnAtchVO vo) throws Exception;

	/**
	 * 컬럼메타 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GvMetaColumnAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyGvMetaColumnAtch(GvMetaColumnAtchVO vo) throws Exception;

	/**
	 * 컬럼메타 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GvMetaColumnAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void removeGvMetaColumnAtch(GvMetaColumnAtchVO vo) throws Exception;

	/**
	 * 컬럼메타 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvMetaColumnAtchVO
	 * @return 조회한 컬럼메타 첨부
	 * @exception Exception
	 */
	GvMetaColumnAtchVO retrieveGvMetaColumnAtch(GvMetaColumnAtchVO vo) throws Exception;

	/**
	 * 컬럼메타 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 컬럼메타 첨부 목록
	 * @exception Exception
	 */
	List<?> retrieveGvMetaColumnAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 컬럼메타 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 컬럼메타 첨부 총 갯수
	 * @exception
	 */
	int retrieveGvMetaColumnAtchListCnt(CmmDefaultVO searchVO);

}
