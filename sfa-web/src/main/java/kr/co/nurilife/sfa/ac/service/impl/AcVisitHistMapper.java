package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcVisitHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcVisitHistMapper.java
 * @Description : 방문활동 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.17     김성훈         최초생성
 * @ 2018.07.20     박지영         CSR-2018-0480 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acVisitHistMapper")
public interface AcVisitHistMapper {

	/** 방문활동 변경이력 등록 */
	void registAcVisitHist(AcVisitHistVO vo) throws Exception;

	/** 방문활동 변경이력 수정 */
	void modifyAcVisitHist(AcVisitHistVO vo) throws Exception;

	/** 방문활동 변경이력 삭제 */
	void removeAcVisitHist(AcVisitHistVO vo) throws Exception;

	/** 방문활동 변경이력 상세조회 */
	AcVisitHistVO retrieveAcVisitHist(AcVisitHistVO vo) throws Exception;

	/** 방문활동 변경이력 목록조회 */
	List<?> retrieveAcVisitHistList(CmmDefaultVO searchVO) throws Exception;

	/** 방문활동 변경이력 목록 건수 */
	int retrieveAcVisitHistListCnt(CmmDefaultVO searchVO);

}
