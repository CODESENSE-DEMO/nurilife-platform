package kr.co.nurilife.sfa.rm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RmDismissService.java
 * @Description : 해촉 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.13     서준호         최초생성
 * @ 2017.06.14     황보람         CSR-2017-0656 정렬순서 변경
 * @ 2018.05.12     박지영         CSR-2018-0083 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RmDismissService {

	/**
	 * 해촉을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmDismissVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRmDismiss(RmDismissVO vo) throws Exception;

	/**
	 * 해촉을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmDismissVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRmDismiss(RmDismissVO vo) throws Exception;

	/**
	 * 해촉을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmDismissVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRmDismiss(RmDismissVO vo) throws Exception;

	/**
	 * 해촉을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmDismissVO
	 * @return 조회한 해촉
	 * @exception Exception
	 */
	RmDismissVO retrieveRmDismiss(RmDismissVO vo) throws Exception;

	/**
	 * 해촉 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해촉 목록
	 * @exception Exception
	 */
	List<?> retrieveRmDismissList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 해촉 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해촉 총 갯수
	 * @exception
	 */
	int retrieveRmDismissListCnt(CmmDefaultVO searchVO);

}
