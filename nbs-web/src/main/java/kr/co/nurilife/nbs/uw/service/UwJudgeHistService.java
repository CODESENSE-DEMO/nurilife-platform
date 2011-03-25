package kr.co.nurilife.nbs.uw.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : UwJudgeHistService.java
 * @Description : 심사이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.03     박지영         최초생성
 * @ 2012.12.08     서준호         CSR-2012-0207 페이징 오류 수정
 * @ 2017.03.07     최동욱         CSR-2017-0749 예외처리 보완
 * @ 2021.12.25     이정민         CSR-2021-0553 권한 체크 추가
 * @ 2024.11.03     신미경         CSR-2024-0517 페이징 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2011.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface UwJudgeHistService {

	/**
	 * 심사이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwJudgeHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertUwJudgeHist(UwJudgeHistVO vo) throws Exception;

	/**
	 * 심사이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwJudgeHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateUwJudgeHist(UwJudgeHistVO vo) throws Exception;

	/**
	 * 심사이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwJudgeHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteUwJudgeHist(UwJudgeHistVO vo) throws Exception;

	/**
	 * 심사이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwJudgeHistVO
	 * @return 조회한 심사이력
	 * @exception Exception
	 */
	UwJudgeHistVO selectUwJudgeHist(UwJudgeHistVO vo) throws Exception;

	/**
	 * 심사이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사이력 목록
	 * @exception Exception
	 */
	List<?> selectUwJudgeHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 심사이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사이력 총 갯수
	 * @exception
	 */
	int selectUwJudgeHistListTotCnt(CmmDefaultVO searchVO);

}
