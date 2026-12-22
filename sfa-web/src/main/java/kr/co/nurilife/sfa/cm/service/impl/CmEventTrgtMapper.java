package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.cm.service.CmEventTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CmEventTrgtMapper.java
 * @Description : 고객이벤트 처리대상 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     오지은         최초생성
 * @ 2021.03.21     임재현         CSR-2021-0552 컬럼 추가에 따른 수정
 * @ 2022.10.19     김성훈         CSR-2022-0769 차세대 전환 대응
 * @ 2023.10.18     오지은         CSR-2023-0111 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cmEventTrgtMapper")
public interface CmEventTrgtMapper {

	/** 고객이벤트 처리대상 등록 */
	void registCmEventTrgt(CmEventTrgtVO vo) throws Exception;

	/** 고객이벤트 처리대상 수정 */
	void modifyCmEventTrgt(CmEventTrgtVO vo) throws Exception;

	/** 고객이벤트 처리대상 삭제 */
	void removeCmEventTrgt(CmEventTrgtVO vo) throws Exception;

	/** 고객이벤트 처리대상 상세조회 */
	CmEventTrgtVO retrieveCmEventTrgt(CmEventTrgtVO vo) throws Exception;

	/** 고객이벤트 처리대상 목록조회 */
	List<?> retrieveCmEventTrgtList(CmmDefaultVO searchVO) throws Exception;

	/** 고객이벤트 처리대상 목록 건수 */
	int retrieveCmEventTrgtListCnt(CmmDefaultVO searchVO);

}
