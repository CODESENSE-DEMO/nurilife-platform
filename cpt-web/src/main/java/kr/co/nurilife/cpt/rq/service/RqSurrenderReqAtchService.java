package kr.co.nurilife.cpt.rq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqSurrenderReqAtchService.java
 * @Description : 해약신청 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.14     황보람         최초생성
 * @ 2020.06.21     윤태식         CSR-2020-0232 개인정보 마스킹 적용
 * @ 2021.05.21     정수진         CSR-2021-0337 신규 상품 대응
 * @ 2022.02.17     임재현         CSR-2022-0281 검색조건 기본값 변경
 * @ 2023.07.01     강민호         CSR-2023-0590 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RqSurrenderReqAtchService {

	/**
	 * 해약신청 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqSurrenderReqAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRqSurrenderReqAtch(RqSurrenderReqAtchVO vo) throws Exception;

	/**
	 * 해약신청 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqSurrenderReqAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRqSurrenderReqAtch(RqSurrenderReqAtchVO vo) throws Exception;

	/**
	 * 해약신청 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqSurrenderReqAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRqSurrenderReqAtch(RqSurrenderReqAtchVO vo) throws Exception;

	/**
	 * 해약신청 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqSurrenderReqAtchVO
	 * @return 조회한 해약신청 첨부
	 * @exception Exception
	 */
	RqSurrenderReqAtchVO retrieveRqSurrenderReqAtch(RqSurrenderReqAtchVO vo) throws Exception;

	/**
	 * 해약신청 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 첨부 목록
	 * @exception Exception
	 */
	List<?> retrieveRqSurrenderReqAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 해약신청 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 첨부 총 갯수
	 * @exception
	 */
	int retrieveRqSurrenderReqAtchListCnt(CmmDefaultVO searchVO);

}
