package kr.co.nurilife.sfa.ac.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcScheduleNotiService.java
 * @Description : 영업일정 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     신미경         최초생성
 * @ 2018.06.22     조은비         CSR-2018-0169 불필요 로그 정리
 * @ 2020.09.19     박지영         CSR-2020-0900 권한 체크 추가
 * @ 2023.02.19     김성훈         CSR-2023-0870 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface AcScheduleNotiService {

	/**
	 * 영업일정 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcScheduleNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registAcScheduleNoti(AcScheduleNotiVO vo) throws Exception;

	/**
	 * 영업일정 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcScheduleNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyAcScheduleNoti(AcScheduleNotiVO vo) throws Exception;

	/**
	 * 영업일정 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcScheduleNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removeAcScheduleNoti(AcScheduleNotiVO vo) throws Exception;

	/**
	 * 영업일정 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcScheduleNotiVO
	 * @return 조회한 영업일정 통지
	 * @exception Exception
	 */
	AcScheduleNotiVO retrieveAcScheduleNoti(AcScheduleNotiVO vo) throws Exception;

	/**
	 * 영업일정 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업일정 통지 목록
	 * @exception Exception
	 */
	List<?> retrieveAcScheduleNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 영업일정 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업일정 통지 총 갯수
	 * @exception
	 */
	int retrieveAcScheduleNotiListCnt(CmmDefaultVO searchVO);

}
