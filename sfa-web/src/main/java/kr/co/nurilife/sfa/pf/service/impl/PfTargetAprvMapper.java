package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfTargetAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfTargetAprvMapper.java
 * @Description : 영업목표 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     권혁진         최초생성
 * @ 2016.12.12     황보람         CSR-2016-0705 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfTargetAprvMapper")
public interface PfTargetAprvMapper {

	/** 영업목표 결재 등록 */
	void registPfTargetAprv(PfTargetAprvVO vo) throws Exception;

	/** 영업목표 결재 수정 */
	void modifyPfTargetAprv(PfTargetAprvVO vo) throws Exception;

	/** 영업목표 결재 삭제 */
	void removePfTargetAprv(PfTargetAprvVO vo) throws Exception;

	/** 영업목표 결재 상세조회 */
	PfTargetAprvVO retrievePfTargetAprv(PfTargetAprvVO vo) throws Exception;

	/** 영업목표 결재 목록조회 */
	List<?> retrievePfTargetAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 영업목표 결재 목록 건수 */
	int retrievePfTargetAprvListCnt(CmmDefaultVO searchVO);

}
