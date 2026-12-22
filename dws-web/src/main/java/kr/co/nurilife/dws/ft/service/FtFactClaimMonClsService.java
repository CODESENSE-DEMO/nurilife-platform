package kr.co.nurilife.dws.ft.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactClaimMonClsService.java
 * @Description : 보험금팩트 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     박지영         최초생성
 * @ 2021.02.14     서준호         CSR-2021-0494 컬럼 추가에 따른 수정
 * @ 2023.04.10     이정민         CSR-2023-0159 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FtFactClaimMonClsService {

	/**
	 * 보험금팩트 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactClaimMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registFtFactClaimMonCls(FtFactClaimMonClsVO vo) throws Exception;

	/**
	 * 보험금팩트 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactClaimMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyFtFactClaimMonCls(FtFactClaimMonClsVO vo) throws Exception;

	/**
	 * 보험금팩트 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactClaimMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void removeFtFactClaimMonCls(FtFactClaimMonClsVO vo) throws Exception;

	/**
	 * 보험금팩트 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactClaimMonClsVO
	 * @return 조회한 보험금팩트 월마감
	 * @exception Exception
	 */
	FtFactClaimMonClsVO retrieveFtFactClaimMonCls(FtFactClaimMonClsVO vo) throws Exception;

	/**
	 * 보험금팩트 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금팩트 월마감 목록
	 * @exception Exception
	 */
	List<?> retrieveFtFactClaimMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 보험금팩트 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금팩트 월마감 총 갯수
	 * @exception
	 */
	int retrieveFtFactClaimMonClsListCnt(CmmDefaultVO searchVO);

}
