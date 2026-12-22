package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcScheduleNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcScheduleNotiMapper.java
 * @Description : 영업일정 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     조은비         최초생성
 * @ 2020.09.28     권혁진         CSR-2020-0454 개인정보 마스킹 적용
 * @ 2023.07.10     장혜린         CSR-2023-0179 권한 체크 추가
 * @ 2024.12.24     김성훈         CSR-2024-0059 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acScheduleNotiMapper")
public interface AcScheduleNotiMapper {

	/** 영업일정 통지 등록 */
	void registAcScheduleNoti(AcScheduleNotiVO vo) throws Exception;

	/** 영업일정 통지 수정 */
	void modifyAcScheduleNoti(AcScheduleNotiVO vo) throws Exception;

	/** 영업일정 통지 삭제 */
	void removeAcScheduleNoti(AcScheduleNotiVO vo) throws Exception;

	/** 영업일정 통지 상세조회 */
	AcScheduleNotiVO retrieveAcScheduleNoti(AcScheduleNotiVO vo) throws Exception;

	/** 영업일정 통지 목록조회 */
	List<?> retrieveAcScheduleNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 영업일정 통지 목록 건수 */
	int retrieveAcScheduleNotiListCnt(CmmDefaultVO searchVO);

}
