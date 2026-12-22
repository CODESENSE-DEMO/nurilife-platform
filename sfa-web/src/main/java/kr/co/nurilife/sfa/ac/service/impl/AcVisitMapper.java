package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcVisitVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcVisitMapper.java
 * @Description : 방문활동 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     조은비         최초생성
 * @ 2016.06.16     박지영         CSR-2016-0497 운영 오류 수정
 * @ 2017.04.06     권혁진         CSR-2017-0337 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acVisitMapper")
public interface AcVisitMapper {

	/** 방문활동 등록 */
	void registAcVisit(AcVisitVO vo) throws Exception;

	/** 방문활동 수정 */
	void modifyAcVisit(AcVisitVO vo) throws Exception;

	/** 방문활동 삭제 */
	void removeAcVisit(AcVisitVO vo) throws Exception;

	/** 방문활동 상세조회 */
	AcVisitVO retrieveAcVisit(AcVisitVO vo) throws Exception;

	/** 방문활동 목록조회 */
	List<?> retrieveAcVisitList(CmmDefaultVO searchVO) throws Exception;

	/** 방문활동 목록 건수 */
	int retrieveAcVisitListCnt(CmmDefaultVO searchVO);

}
