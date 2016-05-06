package kr.co.nurilife.nbs.ag.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.ag.service.AgCommRateVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AgCommRateMapper.java
 * @Description : 수수료율 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.02     권혁진         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2016.05.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("agCommRateMapper")
public interface AgCommRateMapper {

	/** 수수료율 등록 */
	void registAgCommRate(AgCommRateVO vo) throws Exception;

	/** 수수료율 수정 */
	void modifyAgCommRate(AgCommRateVO vo) throws Exception;

	/** 수수료율 삭제 */
	void removeAgCommRate(AgCommRateVO vo) throws Exception;

	/** 수수료율 상세조회 */
	AgCommRateVO retrieveAgCommRate(AgCommRateVO vo) throws Exception;

	/** 수수료율 목록조회 */
	List<?> retrieveAgCommRateList(CmmDefaultVO searchVO) throws Exception;

	/** 수수료율 목록 건수 */
	int retrieveAgCommRateListCnt(CmmDefaultVO searchVO);

}
