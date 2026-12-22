package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.kp.service.KpKpiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : KpKpiMapper.java
 * @Description : 핵심지표 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.25     임재현         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("kpKpiMapper")
public interface KpKpiMapper {

	/** 핵심지표 등록 */
	void registKpKpi(KpKpiVO vo) throws Exception;

	/** 핵심지표 수정 */
	void modifyKpKpi(KpKpiVO vo) throws Exception;

	/** 핵심지표 삭제 */
	void removeKpKpi(KpKpiVO vo) throws Exception;

	/** 핵심지표 상세조회 */
	KpKpiVO retrieveKpKpi(KpKpiVO vo) throws Exception;

	/** 핵심지표 목록조회 */
	List<?> retrieveKpKpiList(CmmDefaultVO searchVO) throws Exception;

	/** 핵심지표 목록 건수 */
	int retrieveKpKpiListCnt(CmmDefaultVO searchVO);

}
