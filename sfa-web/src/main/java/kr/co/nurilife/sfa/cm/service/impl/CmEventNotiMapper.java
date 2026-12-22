package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.cm.service.CmEventNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CmEventNotiMapper.java
 * @Description : 고객이벤트 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.19     박지영         최초생성
 * @ 2016.02.26     신미경         CSR-2016-0137 성능 개선(인덱스 힌트 추가)
 * @ 2017.04.11     서준호         CSR-2017-0098 검색조건 기본값 변경
 * @ 2024.11.04     이정민         CSR-2024-0682 페이징 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cmEventNotiMapper")
public interface CmEventNotiMapper {

	/** 고객이벤트 통지 등록 */
	void registCmEventNoti(CmEventNotiVO vo) throws Exception;

	/** 고객이벤트 통지 수정 */
	void modifyCmEventNoti(CmEventNotiVO vo) throws Exception;

	/** 고객이벤트 통지 삭제 */
	void removeCmEventNoti(CmEventNotiVO vo) throws Exception;

	/** 고객이벤트 통지 상세조회 */
	CmEventNotiVO retrieveCmEventNoti(CmEventNotiVO vo) throws Exception;

	/** 고객이벤트 통지 목록조회 */
	List<?> retrieveCmEventNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 고객이벤트 통지 목록 건수 */
	int retrieveCmEventNotiListCnt(CmmDefaultVO searchVO);

}
