package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.rm.service.RmRecruitVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RmRecruitMapper.java
 * @Description : 위촉 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.08     황보람         최초생성
 * @ 2024.01.18     황보람         CSR-2024-0567 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rmRecruitMapper")
public interface RmRecruitMapper {

	/** 위촉 등록 */
	void registRmRecruit(RmRecruitVO vo) throws Exception;

	/** 위촉 수정 */
	void modifyRmRecruit(RmRecruitVO vo) throws Exception;

	/** 위촉 삭제 */
	void removeRmRecruit(RmRecruitVO vo) throws Exception;

	/** 위촉 상세조회 */
	RmRecruitVO retrieveRmRecruit(RmRecruitVO vo) throws Exception;

	/** 위촉 목록조회 */
	List<?> retrieveRmRecruitList(CmmDefaultVO searchVO) throws Exception;

	/** 위촉 목록 건수 */
	int retrieveRmRecruitListCnt(CmmDefaultVO searchVO);

}
