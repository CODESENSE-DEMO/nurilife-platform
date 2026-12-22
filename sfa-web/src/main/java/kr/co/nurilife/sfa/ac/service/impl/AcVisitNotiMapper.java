package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcVisitNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcVisitNotiMapper.java
 * @Description : 방문활동 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.15     한승우         최초생성
 * @ 2019.01.17     강민호         CSR-2019-0045 운영 오류 수정
 * @ 2024.12.06     최동욱         CSR-2024-0030 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acVisitNotiMapper")
public interface AcVisitNotiMapper {

	/** 방문활동 통지 등록 */
	void registAcVisitNoti(AcVisitNotiVO vo) throws Exception;

	/** 방문활동 통지 수정 */
	void modifyAcVisitNoti(AcVisitNotiVO vo) throws Exception;

	/** 방문활동 통지 삭제 */
	void removeAcVisitNoti(AcVisitNotiVO vo) throws Exception;

	/** 방문활동 통지 상세조회 */
	AcVisitNotiVO retrieveAcVisitNoti(AcVisitNotiVO vo) throws Exception;

	/** 방문활동 통지 목록조회 */
	List<?> retrieveAcVisitNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 방문활동 통지 목록 건수 */
	int retrieveAcVisitNotiListCnt(CmmDefaultVO searchVO);

}
