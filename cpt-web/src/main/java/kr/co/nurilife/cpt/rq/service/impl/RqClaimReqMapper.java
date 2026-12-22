package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqClaimReqVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqClaimReqMapper.java
 * @Description : 보험금청구 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     장혜린         최초생성
 * @ 2020.10.18     이정민         CSR-2020-0888 차세대 전환 대응
 * @ 2021.05.21     강민호         CSR-2021-0106 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqClaimReqMapper")
public interface RqClaimReqMapper {

	/** 보험금청구 등록 */
	void registRqClaimReq(RqClaimReqVO vo) throws Exception;

	/** 보험금청구 수정 */
	void modifyRqClaimReq(RqClaimReqVO vo) throws Exception;

	/** 보험금청구 삭제 */
	void removeRqClaimReq(RqClaimReqVO vo) throws Exception;

	/** 보험금청구 상세조회 */
	RqClaimReqVO retrieveRqClaimReq(RqClaimReqVO vo) throws Exception;

	/** 보험금청구 목록조회 */
	List<?> retrieveRqClaimReqList(CmmDefaultVO searchVO) throws Exception;

	/** 보험금청구 목록 건수 */
	int retrieveRqClaimReqListCnt(CmmDefaultVO searchVO);

}
