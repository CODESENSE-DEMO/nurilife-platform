package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbInCallDtlService.java
 * @Description : 인바운드콜 상세 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     오지은         최초생성
 * @ 2014.02.05     박지영         CSR-2014-0733 운영 오류 수정
 * @ 2016.02.04     임재현         CSR-2016-0505 권한 체크 추가
 * @ 2024.06.01     임재현         CSR-2024-0075 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbInCallDtlService {

	/**
	 * 인바운드콜 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbInCallDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCbInCallDtl(CbInCallDtlVO vo) throws Exception;

	/**
	 * 인바운드콜 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbInCallDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCbInCallDtl(CbInCallDtlVO vo) throws Exception;

	/**
	 * 인바운드콜 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbInCallDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCbInCallDtl(CbInCallDtlVO vo) throws Exception;

	/**
	 * 인바운드콜 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallDtlVO
	 * @return 조회한 인바운드콜 상세
	 * @exception Exception
	 */
	CbInCallDtlVO selectCbInCallDtl(CbInCallDtlVO vo) throws Exception;

	/**
	 * 인바운드콜 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 상세 목록
	 * @exception Exception
	 */
	List<?> selectCbInCallDtlList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 인바운드콜 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 상세 총 갯수
	 * @exception
	 */
	int selectCbInCallDtlListTotCnt(CmmDefaultVO searchVO);

}
