package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbInCallErrService.java
 * @Description : 인바운드콜 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     서준호         최초생성
 * @ 2014.03.03     장혜린         CSR-2014-0808 신규 상품 대응
 * @ 2016.05.13     한승우         CSR-2016-0617 상품 개정 반영
 * @ 2021.07.10     한승우         CSR-2021-0842 조회조건 추가
 * @ 2024.07.10     정수진         CSR-2024-0471 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbInCallErrService {

	/**
	 * 인바운드콜 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbInCallErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCbInCallErr(CbInCallErrVO vo) throws Exception;

	/**
	 * 인바운드콜 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbInCallErrVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCbInCallErr(CbInCallErrVO vo) throws Exception;

	/**
	 * 인바운드콜 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbInCallErrVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCbInCallErr(CbInCallErrVO vo) throws Exception;

	/**
	 * 인바운드콜 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallErrVO
	 * @return 조회한 인바운드콜 오류
	 * @exception Exception
	 */
	CbInCallErrVO selectCbInCallErr(CbInCallErrVO vo) throws Exception;

	/**
	 * 인바운드콜 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 오류 목록
	 * @exception Exception
	 */
	List<?> selectCbInCallErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 인바운드콜 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 오류 총 갯수
	 * @exception
	 */
	int selectCbInCallErrListTotCnt(CmmDefaultVO searchVO);

}
