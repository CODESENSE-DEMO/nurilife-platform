package kr.co.nurilife.cpt.rq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqClaimReqNotiService.java
 * @Description : 보험금청구 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.10     최동욱         최초생성
 * @ 2019.04.04     장혜린         CSR-2019-0271 페이징 오류 수정
 * @ 2020.06.15     한승우         CSR-2020-0552 검색조건 기본값 변경
 * @ 2024.08.13     박지영         CSR-2024-0107 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RqClaimReqNotiService {

	/**
	 * 보험금청구 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqClaimReqNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRqClaimReqNoti(RqClaimReqNotiVO vo) throws Exception;

	/**
	 * 보험금청구 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqClaimReqNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRqClaimReqNoti(RqClaimReqNotiVO vo) throws Exception;

	/**
	 * 보험금청구 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqClaimReqNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRqClaimReqNoti(RqClaimReqNotiVO vo) throws Exception;

	/**
	 * 보험금청구 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqClaimReqNotiVO
	 * @return 조회한 보험금청구 통지
	 * @exception Exception
	 */
	RqClaimReqNotiVO retrieveRqClaimReqNoti(RqClaimReqNotiVO vo) throws Exception;

	/**
	 * 보험금청구 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금청구 통지 목록
	 * @exception Exception
	 */
	List<?> retrieveRqClaimReqNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 보험금청구 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금청구 통지 총 갯수
	 * @exception
	 */
	int retrieveRqClaimReqNotiListCnt(CmmDefaultVO searchVO);

}
