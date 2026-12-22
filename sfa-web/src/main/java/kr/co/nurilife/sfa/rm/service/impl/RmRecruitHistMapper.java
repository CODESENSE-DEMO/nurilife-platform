package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.rm.service.RmRecruitHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RmRecruitHistMapper.java
 * @Description : 위촉 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     윤태식         최초생성
 * @ 2019.03.14     이정민         CSR-2019-0468 검색조건 기본값 변경
 * @ 2019.10.03     한승우         CSR-2019-0444 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rmRecruitHistMapper")
public interface RmRecruitHistMapper {

	/** 위촉 변경이력 등록 */
	void registRmRecruitHist(RmRecruitHistVO vo) throws Exception;

	/** 위촉 변경이력 수정 */
	void modifyRmRecruitHist(RmRecruitHistVO vo) throws Exception;

	/** 위촉 변경이력 삭제 */
	void removeRmRecruitHist(RmRecruitHistVO vo) throws Exception;

	/** 위촉 변경이력 상세조회 */
	RmRecruitHistVO retrieveRmRecruitHist(RmRecruitHistVO vo) throws Exception;

	/** 위촉 변경이력 목록조회 */
	List<?> retrieveRmRecruitHistList(CmmDefaultVO searchVO) throws Exception;

	/** 위촉 변경이력 목록 건수 */
	int retrieveRmRecruitHistListCnt(CmmDefaultVO searchVO);

}
