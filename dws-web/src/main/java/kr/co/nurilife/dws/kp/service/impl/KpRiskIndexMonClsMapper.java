package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.kp.service.KpRiskIndexMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : KpRiskIndexMonClsMapper.java
 * @Description : 리스크지표 월마감 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     장혜린         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("kpRiskIndexMonClsMapper")
public interface KpRiskIndexMonClsMapper {

	/** 리스크지표 월마감 등록 */
	void registKpRiskIndexMonCls(KpRiskIndexMonClsVO vo) throws Exception;

	/** 리스크지표 월마감 수정 */
	void modifyKpRiskIndexMonCls(KpRiskIndexMonClsVO vo) throws Exception;

	/** 리스크지표 월마감 삭제 */
	void removeKpRiskIndexMonCls(KpRiskIndexMonClsVO vo) throws Exception;

	/** 리스크지표 월마감 상세조회 */
	KpRiskIndexMonClsVO retrieveKpRiskIndexMonCls(KpRiskIndexMonClsVO vo) throws Exception;

	/** 리스크지표 월마감 목록조회 */
	List<?> retrieveKpRiskIndexMonClsList(CmmDefaultVO searchVO) throws Exception;

	/** 리스크지표 월마감 목록 건수 */
	int retrieveKpRiskIndexMonClsListCnt(CmmDefaultVO searchVO);

}
