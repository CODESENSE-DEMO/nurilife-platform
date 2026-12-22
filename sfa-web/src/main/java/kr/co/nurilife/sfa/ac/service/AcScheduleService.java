package kr.co.nurilife.sfa.ac.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcScheduleService.java
 * @Description : 영업일정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     김성훈         최초생성
 * @ 2022.12.09     신미경         CSR-2022-0836 성능 개선(인덱스 힌트 추가)
 * @ 2024.04.11     조은비         CSR-2024-0398 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface AcScheduleService {

	/**
	 * 영업일정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcScheduleVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registAcSchedule(AcScheduleVO vo) throws Exception;

	/**
	 * 영업일정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcScheduleVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyAcSchedule(AcScheduleVO vo) throws Exception;

	/**
	 * 영업일정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcScheduleVO
	 * @return void형
	 * @exception Exception
	 */
	void removeAcSchedule(AcScheduleVO vo) throws Exception;

	/**
	 * 영업일정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcScheduleVO
	 * @return 조회한 영업일정
	 * @exception Exception
	 */
	AcScheduleVO retrieveAcSchedule(AcScheduleVO vo) throws Exception;

	/**
	 * 영업일정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업일정 목록
	 * @exception Exception
	 */
	List<?> retrieveAcScheduleList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 영업일정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업일정 총 갯수
	 * @exception
	 */
	int retrieveAcScheduleListCnt(CmmDefaultVO searchVO);

}
