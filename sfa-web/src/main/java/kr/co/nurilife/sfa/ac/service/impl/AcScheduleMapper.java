package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcScheduleVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcScheduleMapper.java
 * @Description : 영업일정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     권혁진         최초생성
 * @ 2019.02.18     최동욱         CSR-2019-0307 정렬순서 변경
 * @ 2020.05.08     임재현         CSR-2020-0783 조회조건 추가
 * @ 2024.10.04     박지영         CSR-2024-0862 페이징 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acScheduleMapper")
public interface AcScheduleMapper {

	/** 영업일정 등록 */
	void registAcSchedule(AcScheduleVO vo) throws Exception;

	/** 영업일정 수정 */
	void modifyAcSchedule(AcScheduleVO vo) throws Exception;

	/** 영업일정 삭제 */
	void removeAcSchedule(AcScheduleVO vo) throws Exception;

	/** 영업일정 상세조회 */
	AcScheduleVO retrieveAcSchedule(AcScheduleVO vo) throws Exception;

	/** 영업일정 목록조회 */
	List<?> retrieveAcScheduleList(CmmDefaultVO searchVO) throws Exception;

	/** 영업일정 목록 건수 */
	int retrieveAcScheduleListCnt(CmmDefaultVO searchVO);

}
