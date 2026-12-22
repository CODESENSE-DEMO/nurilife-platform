package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.rm.service.RmRecruitAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RmRecruitAtchMapper.java
 * @Description : 위촉 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.13     조은비         최초생성
 * @ 2021.11.22     김성훈         CSR-2021-0497 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rmRecruitAtchMapper")
public interface RmRecruitAtchMapper {

	/** 위촉 첨부 등록 */
	void registRmRecruitAtch(RmRecruitAtchVO vo) throws Exception;

	/** 위촉 첨부 수정 */
	void modifyRmRecruitAtch(RmRecruitAtchVO vo) throws Exception;

	/** 위촉 첨부 삭제 */
	void removeRmRecruitAtch(RmRecruitAtchVO vo) throws Exception;

	/** 위촉 첨부 상세조회 */
	RmRecruitAtchVO retrieveRmRecruitAtch(RmRecruitAtchVO vo) throws Exception;

	/** 위촉 첨부 목록조회 */
	List<?> retrieveRmRecruitAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 위촉 첨부 목록 건수 */
	int retrieveRmRecruitAtchListCnt(CmmDefaultVO searchVO);

}
