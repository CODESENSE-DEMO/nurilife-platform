package kr.co.nurilife.fis.ar.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ArReceivableMonClsService.java
 * @Description : 미수채권 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     정수진         최초생성
 * @ 2023.04.25     오지은         CSR-2023-0563 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ArReceivableMonClsService {

	/**
	 * 미수채권 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArReceivableMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertArReceivableMonCls(ArReceivableMonClsVO vo) throws Exception;

	/**
	 * 미수채권 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArReceivableMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void updateArReceivableMonCls(ArReceivableMonClsVO vo) throws Exception;

	/**
	 * 미수채권 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArReceivableMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteArReceivableMonCls(ArReceivableMonClsVO vo) throws Exception;

	/**
	 * 미수채권 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableMonClsVO
	 * @return 조회한 미수채권 월마감
	 * @exception Exception
	 */
	ArReceivableMonClsVO selectArReceivableMonCls(ArReceivableMonClsVO vo) throws Exception;

	/**
	 * 미수채권 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 월마감 목록
	 * @exception Exception
	 */
	List<?> selectArReceivableMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 미수채권 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 월마감 총 갯수
	 * @exception
	 */
	int selectArReceivableMonClsListTotCnt(CmmDefaultVO searchVO);

}
