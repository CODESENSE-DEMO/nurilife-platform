package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcScheduleErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcScheduleErrMapper.java
 * @Description : 영업일정 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     박지영         최초생성
 * @ 2017.10.01     한승우         CSR-2017-0026 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acScheduleErrMapper")
public interface AcScheduleErrMapper {

	/** 영업일정 오류 등록 */
	void registAcScheduleErr(AcScheduleErrVO vo) throws Exception;

	/** 영업일정 오류 수정 */
	void modifyAcScheduleErr(AcScheduleErrVO vo) throws Exception;

	/** 영업일정 오류 삭제 */
	void removeAcScheduleErr(AcScheduleErrVO vo) throws Exception;

	/** 영업일정 오류 상세조회 */
	AcScheduleErrVO retrieveAcScheduleErr(AcScheduleErrVO vo) throws Exception;

	/** 영업일정 오류 목록조회 */
	List<?> retrieveAcScheduleErrList(CmmDefaultVO searchVO) throws Exception;

	/** 영업일정 오류 목록 건수 */
	int retrieveAcScheduleErrListCnt(CmmDefaultVO searchVO);

}
