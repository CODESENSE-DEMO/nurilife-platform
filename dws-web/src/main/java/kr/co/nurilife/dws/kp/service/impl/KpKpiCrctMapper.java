package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.kp.service.KpKpiCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : KpKpiCrctMapper.java
 * @Description : 핵심지표 정정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.11     황보람         최초생성
 * @ 2018.07.21     서준호         CSR-2018-0127 화면 항목 변경
 * @ 2018.12.26     박지영         CSR-2018-0254 차세대 전환 대응
 * @ 2020.04.11     김성훈         CSR-2020-0215 운영 오류 수정
 * @ 2023.01.24     오지은         CSR-2023-0513 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("kpKpiCrctMapper")
public interface KpKpiCrctMapper {

	/** 핵심지표 정정 등록 */
	void registKpKpiCrct(KpKpiCrctVO vo) throws Exception;

	/** 핵심지표 정정 수정 */
	void modifyKpKpiCrct(KpKpiCrctVO vo) throws Exception;

	/** 핵심지표 정정 삭제 */
	void removeKpKpiCrct(KpKpiCrctVO vo) throws Exception;

	/** 핵심지표 정정 상세조회 */
	KpKpiCrctVO retrieveKpKpiCrct(KpKpiCrctVO vo) throws Exception;

	/** 핵심지표 정정 목록조회 */
	List<?> retrieveKpKpiCrctList(CmmDefaultVO searchVO) throws Exception;

	/** 핵심지표 정정 목록 건수 */
	int retrieveKpKpiCrctListCnt(CmmDefaultVO searchVO);

}
