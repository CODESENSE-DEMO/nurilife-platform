package kr.co.nurilife.sfa.ed.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : EdEnrollAtchService.java
 * @Description : 수강신청 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     박지영         최초생성
 * @ 2016.09.13     조은비         CSR-2016-0214 성능 개선(인덱스 힌트 추가)
 * @ 2017.12.17     권혁진         CSR-2017-0024 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface EdEnrollAtchService {

	/**
	 * 수강신청 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdEnrollAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registEdEnrollAtch(EdEnrollAtchVO vo) throws Exception;

	/**
	 * 수강신청 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdEnrollAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyEdEnrollAtch(EdEnrollAtchVO vo) throws Exception;

	/**
	 * 수강신청 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdEnrollAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void removeEdEnrollAtch(EdEnrollAtchVO vo) throws Exception;

	/**
	 * 수강신청 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdEnrollAtchVO
	 * @return 조회한 수강신청 첨부
	 * @exception Exception
	 */
	EdEnrollAtchVO retrieveEdEnrollAtch(EdEnrollAtchVO vo) throws Exception;

	/**
	 * 수강신청 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수강신청 첨부 목록
	 * @exception Exception
	 */
	List<?> retrieveEdEnrollAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 수강신청 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수강신청 첨부 총 갯수
	 * @exception
	 */
	int retrieveEdEnrollAtchListCnt(CmmDefaultVO searchVO);

}
