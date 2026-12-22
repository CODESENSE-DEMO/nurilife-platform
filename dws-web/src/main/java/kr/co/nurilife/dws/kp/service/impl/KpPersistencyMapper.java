package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.kp.service.KpPersistencyVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : KpPersistencyMapper.java
 * @Description : 유지율지표 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     조은비         최초생성
 * @ 2019.05.17     오지은         CSR-2019-0680 검색조건 기본값 변경
 * @ 2022.09.26     박지영         CSR-2022-0320 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("kpPersistencyMapper")
public interface KpPersistencyMapper {

	/** 유지율지표 등록 */
	void registKpPersistency(KpPersistencyVO vo) throws Exception;

	/** 유지율지표 수정 */
	void modifyKpPersistency(KpPersistencyVO vo) throws Exception;

	/** 유지율지표 삭제 */
	void removeKpPersistency(KpPersistencyVO vo) throws Exception;

	/** 유지율지표 상세조회 */
	KpPersistencyVO retrieveKpPersistency(KpPersistencyVO vo) throws Exception;

	/** 유지율지표 목록조회 */
	List<?> retrieveKpPersistencyList(CmmDefaultVO searchVO) throws Exception;

	/** 유지율지표 목록 건수 */
	int retrieveKpPersistencyListCnt(CmmDefaultVO searchVO);

}
