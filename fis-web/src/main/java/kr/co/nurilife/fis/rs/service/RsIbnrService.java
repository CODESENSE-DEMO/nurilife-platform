package kr.co.nurilife.fis.rs.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RsIbnrService.java
 * @Description : 미보고발생손해액 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     한승우         최초생성
 * @ 2013.01.25     서준호         CSR-2013-0777 페이징 오류 수정
 * @ 2021.06.04     한승우         CSR-2021-0282 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RsIbnrService {

	/**
	 * 미보고발생손해액을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsIbnrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertRsIbnr(RsIbnrVO vo) throws Exception;

	/**
	 * 미보고발생손해액을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsIbnrVO
	 * @return void형
	 * @exception Exception
	 */
	void updateRsIbnr(RsIbnrVO vo) throws Exception;

	/**
	 * 미보고발생손해액을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsIbnrVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteRsIbnr(RsIbnrVO vo) throws Exception;

	/**
	 * 미보고발생손해액을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrVO
	 * @return 조회한 미보고발생손해액
	 * @exception Exception
	 */
	RsIbnrVO selectRsIbnr(RsIbnrVO vo) throws Exception;

	/**
	 * 미보고발생손해액 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 목록
	 * @exception Exception
	 */
	List<?> selectRsIbnrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 미보고발생손해액 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 총 갯수
	 * @exception
	 */
	int selectRsIbnrListTotCnt(CmmDefaultVO searchVO);

}
