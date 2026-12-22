package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqClaimReqAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqClaimReqAprvMapper.java
 * @Description : 보험금청구 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     서준호         최초생성
 * @ 2022.12.26     정수진         CSR-2022-0361 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqClaimReqAprvMapper")
public interface RqClaimReqAprvMapper {

	/** 보험금청구 결재 등록 */
	void registRqClaimReqAprv(RqClaimReqAprvVO vo) throws Exception;

	/** 보험금청구 결재 수정 */
	void modifyRqClaimReqAprv(RqClaimReqAprvVO vo) throws Exception;

	/** 보험금청구 결재 삭제 */
	void removeRqClaimReqAprv(RqClaimReqAprvVO vo) throws Exception;

	/** 보험금청구 결재 상세조회 */
	RqClaimReqAprvVO retrieveRqClaimReqAprv(RqClaimReqAprvVO vo) throws Exception;

	/** 보험금청구 결재 목록조회 */
	List<?> retrieveRqClaimReqAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 보험금청구 결재 목록 건수 */
	int retrieveRqClaimReqAprvListCnt(CmmDefaultVO searchVO);

}
