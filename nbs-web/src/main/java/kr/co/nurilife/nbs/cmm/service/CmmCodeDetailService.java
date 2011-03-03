package kr.co.nurilife.nbs.cmm.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : CmmCodeDetailService.java
 * @Description : 공통상세코드 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.19     정수진         최초생성
 * @ 2016.02.13     강민호         CSR-2016-0332 검색조건 기본값 변경
 * @ 2016.05.05     박지영         CSR-2016-0802 페이징 오류 수정
 * @ 2021.05.08     권혁진         CSR-2021-0015 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2011.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CmmCodeDetailService {

	/**
	 * 공통상세코드을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmmCodeDetailVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCmmCodeDetail(CmmCodeDetailVO vo) throws Exception;

	/**
	 * 공통상세코드을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmmCodeDetailVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCmmCodeDetail(CmmCodeDetailVO vo) throws Exception;

	/**
	 * 공통상세코드을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmmCodeDetailVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCmmCodeDetail(CmmCodeDetailVO vo) throws Exception;

	/**
	 * 공통상세코드을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmmCodeDetailVO
	 * @return 조회한 공통상세코드
	 * @exception Exception
	 */
	CmmCodeDetailVO selectCmmCodeDetail(CmmCodeDetailVO vo) throws Exception;

	/**
	 * 공통상세코드 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공통상세코드 목록
	 * @exception Exception
	 */
	List<?> selectCmmCodeDetailList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 공통상세코드 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공통상세코드 총 갯수
	 * @exception
	 */
	int selectCmmCodeDetailListTotCnt(CmmDefaultVO searchVO);

}
