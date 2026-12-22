package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfTargetHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfTargetHistMapper.java
 * @Description : 영업목표 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     최동욱         최초생성
 * @ 2018.08.25     조은비         CSR-2018-0611 페이징 오류 수정
 * @ 2021.05.28     임재현         CSR-2021-0657 컬럼 추가에 따른 수정
 * @ 2024.08.09     윤태식         CSR-2024-0781 페이징 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfTargetHistMapper")
public interface PfTargetHistMapper {

	/** 영업목표 변경이력 등록 */
	void registPfTargetHist(PfTargetHistVO vo) throws Exception;

	/** 영업목표 변경이력 수정 */
	void modifyPfTargetHist(PfTargetHistVO vo) throws Exception;

	/** 영업목표 변경이력 삭제 */
	void removePfTargetHist(PfTargetHistVO vo) throws Exception;

	/** 영업목표 변경이력 상세조회 */
	PfTargetHistVO retrievePfTargetHist(PfTargetHistVO vo) throws Exception;

	/** 영업목표 변경이력 목록조회 */
	List<?> retrievePfTargetHistList(CmmDefaultVO searchVO) throws Exception;

	/** 영업목표 변경이력 목록 건수 */
	int retrievePfTargetHistListCnt(CmmDefaultVO searchVO);

}
