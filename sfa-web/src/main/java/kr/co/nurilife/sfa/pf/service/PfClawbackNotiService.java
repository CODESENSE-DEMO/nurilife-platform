package kr.co.nurilife.sfa.pf.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfClawbackNotiService.java
 * @Description : 환수 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     서준호         최초생성
 * @ 2024.04.20     강민호         CSR-2024-0003 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PfClawbackNotiService {

	/**
	 * 환수 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfClawbackNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPfClawbackNoti(PfClawbackNotiVO vo) throws Exception;

	/**
	 * 환수 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfClawbackNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPfClawbackNoti(PfClawbackNotiVO vo) throws Exception;

	/**
	 * 환수 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfClawbackNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removePfClawbackNoti(PfClawbackNotiVO vo) throws Exception;

	/**
	 * 환수 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfClawbackNotiVO
	 * @return 조회한 환수 통지
	 * @exception Exception
	 */
	PfClawbackNotiVO retrievePfClawbackNoti(PfClawbackNotiVO vo) throws Exception;

	/**
	 * 환수 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환수 통지 목록
	 * @exception Exception
	 */
	List<?> retrievePfClawbackNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 환수 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환수 통지 총 갯수
	 * @exception
	 */
	int retrievePfClawbackNotiListCnt(CmmDefaultVO searchVO);

}
