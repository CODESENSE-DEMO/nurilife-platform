package kr.co.nurilife.fis.ar.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ArReceivableService.java
 * @Description : 미수채권 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     박지영         최초생성
 * @ 2013.12.23     장혜린         CSR-2013-0612 화면 항목 변경
 * @ 2023.03.17     박지영         CSR-2023-0256 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ArReceivableService {

	/**
	 * 미수채권을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArReceivableVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertArReceivable(ArReceivableVO vo) throws Exception;

	/**
	 * 미수채권을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArReceivableVO
	 * @return void형
	 * @exception Exception
	 */
	void updateArReceivable(ArReceivableVO vo) throws Exception;

	/**
	 * 미수채권을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArReceivableVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteArReceivable(ArReceivableVO vo) throws Exception;

	/**
	 * 미수채권을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableVO
	 * @return 조회한 미수채권
	 * @exception Exception
	 */
	ArReceivableVO selectArReceivable(ArReceivableVO vo) throws Exception;

	/**
	 * 미수채권 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 목록
	 * @exception Exception
	 */
	List<?> selectArReceivableList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 미수채권 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 총 갯수
	 * @exception
	 */
	int selectArReceivableListTotCnt(CmmDefaultVO searchVO);

}
