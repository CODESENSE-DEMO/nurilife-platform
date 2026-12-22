package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.kp.service.KpRiskIndexErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : KpRiskIndexErrMapper.java
 * @Description : 리스크지표 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     김성훈         최초생성
 * @ 2020.01.14     조은비         CSR-2020-0263 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("kpRiskIndexErrMapper")
public interface KpRiskIndexErrMapper {

	/** 리스크지표 오류 등록 */
	void registKpRiskIndexErr(KpRiskIndexErrVO vo) throws Exception;

	/** 리스크지표 오류 수정 */
	void modifyKpRiskIndexErr(KpRiskIndexErrVO vo) throws Exception;

	/** 리스크지표 오류 삭제 */
	void removeKpRiskIndexErr(KpRiskIndexErrVO vo) throws Exception;

	/** 리스크지표 오류 상세조회 */
	KpRiskIndexErrVO retrieveKpRiskIndexErr(KpRiskIndexErrVO vo) throws Exception;

	/** 리스크지표 오류 목록조회 */
	List<?> retrieveKpRiskIndexErrList(CmmDefaultVO searchVO) throws Exception;

	/** 리스크지표 오류 목록 건수 */
	int retrieveKpRiskIndexErrListCnt(CmmDefaultVO searchVO);

}
