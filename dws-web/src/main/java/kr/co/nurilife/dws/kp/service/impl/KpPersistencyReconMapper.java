package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.kp.service.KpPersistencyReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : KpPersistencyReconMapper.java
 * @Description : 유지율지표 대사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.16     서준호         최초생성
 * @ 2018.11.13     김성훈         CSR-2018-0419 조회조건 추가
 * @ 2021.04.24     이정민         CSR-2021-0601 정렬순서 변경
 * @ 2023.07.27     강민호         CSR-2023-0247 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("kpPersistencyReconMapper")
public interface KpPersistencyReconMapper {

	/** 유지율지표 대사 등록 */
	void registKpPersistencyRecon(KpPersistencyReconVO vo) throws Exception;

	/** 유지율지표 대사 수정 */
	void modifyKpPersistencyRecon(KpPersistencyReconVO vo) throws Exception;

	/** 유지율지표 대사 삭제 */
	void removeKpPersistencyRecon(KpPersistencyReconVO vo) throws Exception;

	/** 유지율지표 대사 상세조회 */
	KpPersistencyReconVO retrieveKpPersistencyRecon(KpPersistencyReconVO vo) throws Exception;

	/** 유지율지표 대사 목록조회 */
	List<?> retrieveKpPersistencyReconList(CmmDefaultVO searchVO) throws Exception;

	/** 유지율지표 대사 목록 건수 */
	int retrieveKpPersistencyReconListCnt(CmmDefaultVO searchVO);

}
