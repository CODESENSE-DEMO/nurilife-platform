package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.kp.service.KpRiskIndexNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : KpRiskIndexNotiMapper.java
 * @Description : 리스크지표 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.14     김성훈         최초생성
 * @ 2024.07.10     신미경         CSR-2024-0038 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("kpRiskIndexNotiMapper")
public interface KpRiskIndexNotiMapper {

	/** 리스크지표 통지 등록 */
	void registKpRiskIndexNoti(KpRiskIndexNotiVO vo) throws Exception;

	/** 리스크지표 통지 수정 */
	void modifyKpRiskIndexNoti(KpRiskIndexNotiVO vo) throws Exception;

	/** 리스크지표 통지 삭제 */
	void removeKpRiskIndexNoti(KpRiskIndexNotiVO vo) throws Exception;

	/** 리스크지표 통지 상세조회 */
	KpRiskIndexNotiVO retrieveKpRiskIndexNoti(KpRiskIndexNotiVO vo) throws Exception;

	/** 리스크지표 통지 목록조회 */
	List<?> retrieveKpRiskIndexNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 리스크지표 통지 목록 건수 */
	int retrieveKpRiskIndexNotiListCnt(CmmDefaultVO searchVO);

}
