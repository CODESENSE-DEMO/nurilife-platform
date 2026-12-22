package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.kp.service.KpKpiAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : KpKpiAprvMapper.java
 * @Description : 핵심지표 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.28     한승우         최초생성
 * @ 2021.06.14     권혁진         CSR-2021-0074 조회조건 추가
 * @ 2023.11.09     최동욱         CSR-2023-0395 권한 체크 추가
 * @ 2024.03.11     박지영         CSR-2024-0789 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("kpKpiAprvMapper")
public interface KpKpiAprvMapper {

	/** 핵심지표 결재 등록 */
	void registKpKpiAprv(KpKpiAprvVO vo) throws Exception;

	/** 핵심지표 결재 수정 */
	void modifyKpKpiAprv(KpKpiAprvVO vo) throws Exception;

	/** 핵심지표 결재 삭제 */
	void removeKpKpiAprv(KpKpiAprvVO vo) throws Exception;

	/** 핵심지표 결재 상세조회 */
	KpKpiAprvVO retrieveKpKpiAprv(KpKpiAprvVO vo) throws Exception;

	/** 핵심지표 결재 목록조회 */
	List<?> retrieveKpKpiAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 핵심지표 결재 목록 건수 */
	int retrieveKpKpiAprvListCnt(CmmDefaultVO searchVO);

}
