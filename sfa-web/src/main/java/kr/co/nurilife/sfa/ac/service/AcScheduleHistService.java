package kr.co.nurilife.sfa.ac.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcScheduleHistService.java
 * @Description : 영업일정 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     윤태식         최초생성
 * @ 2018.11.28     김성훈         CSR-2018-0614 페이징 오류 수정
 * @ 2022.12.27     조은비         CSR-2022-0017 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface AcScheduleHistService {

	/**
	 * 영업일정 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcScheduleHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registAcScheduleHist(AcScheduleHistVO vo) throws Exception;

	/**
	 * 영업일정 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcScheduleHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyAcScheduleHist(AcScheduleHistVO vo) throws Exception;

	/**
	 * 영업일정 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcScheduleHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeAcScheduleHist(AcScheduleHistVO vo) throws Exception;

	/**
	 * 영업일정 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcScheduleHistVO
	 * @return 조회한 영업일정 변경이력
	 * @exception Exception
	 */
	AcScheduleHistVO retrieveAcScheduleHist(AcScheduleHistVO vo) throws Exception;

	/**
	 * 영업일정 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업일정 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveAcScheduleHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 영업일정 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업일정 변경이력 총 갯수
	 * @exception
	 */
	int retrieveAcScheduleHistListCnt(CmmDefaultVO searchVO);

}
