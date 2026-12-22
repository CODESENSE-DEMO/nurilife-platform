package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.kp.service.KpRiskIndexVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : KpRiskIndexMapper.java
 * @Description : 리스크지표 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     조은비         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("kpRiskIndexMapper")
public interface KpRiskIndexMapper {

	/** 리스크지표 등록 */
	void registKpRiskIndex(KpRiskIndexVO vo) throws Exception;

	/** 리스크지표 수정 */
	void modifyKpRiskIndex(KpRiskIndexVO vo) throws Exception;

	/** 리스크지표 삭제 */
	void removeKpRiskIndex(KpRiskIndexVO vo) throws Exception;

	/** 리스크지표 상세조회 */
	KpRiskIndexVO retrieveKpRiskIndex(KpRiskIndexVO vo) throws Exception;

	/** 리스크지표 목록조회 */
	List<?> retrieveKpRiskIndexList(CmmDefaultVO searchVO) throws Exception;

	/** 리스크지표 목록 건수 */
	int retrieveKpRiskIndexListCnt(CmmDefaultVO searchVO);

}
