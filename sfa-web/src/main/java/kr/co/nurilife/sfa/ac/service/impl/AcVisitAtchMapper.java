package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcVisitAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcVisitAtchMapper.java
 * @Description : 방문활동 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     정수진         최초생성
 * @ 2018.06.13     김성훈         CSR-2018-0192 운영 오류 수정
 * @ 2019.01.19     서준호         CSR-2019-0814 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acVisitAtchMapper")
public interface AcVisitAtchMapper {

	/** 방문활동 첨부 등록 */
	void registAcVisitAtch(AcVisitAtchVO vo) throws Exception;

	/** 방문활동 첨부 수정 */
	void modifyAcVisitAtch(AcVisitAtchVO vo) throws Exception;

	/** 방문활동 첨부 삭제 */
	void removeAcVisitAtch(AcVisitAtchVO vo) throws Exception;

	/** 방문활동 첨부 상세조회 */
	AcVisitAtchVO retrieveAcVisitAtch(AcVisitAtchVO vo) throws Exception;

	/** 방문활동 첨부 목록조회 */
	List<?> retrieveAcVisitAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 방문활동 첨부 목록 건수 */
	int retrieveAcVisitAtchListCnt(CmmDefaultVO searchVO);

}
