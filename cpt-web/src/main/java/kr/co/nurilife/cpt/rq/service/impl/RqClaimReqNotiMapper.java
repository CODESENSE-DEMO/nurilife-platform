package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqClaimReqNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqClaimReqNotiMapper.java
 * @Description : 보험금청구 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     김성훈         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqClaimReqNotiMapper")
public interface RqClaimReqNotiMapper {

	/** 보험금청구 통지 등록 */
	void registRqClaimReqNoti(RqClaimReqNotiVO vo) throws Exception;

	/** 보험금청구 통지 수정 */
	void modifyRqClaimReqNoti(RqClaimReqNotiVO vo) throws Exception;

	/** 보험금청구 통지 삭제 */
	void removeRqClaimReqNoti(RqClaimReqNotiVO vo) throws Exception;

	/** 보험금청구 통지 상세조회 */
	RqClaimReqNotiVO retrieveRqClaimReqNoti(RqClaimReqNotiVO vo) throws Exception;

	/** 보험금청구 통지 목록조회 */
	List<?> retrieveRqClaimReqNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 보험금청구 통지 목록 건수 */
	int retrieveRqClaimReqNotiListCnt(CmmDefaultVO searchVO);

}
