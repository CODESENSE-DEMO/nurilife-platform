package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqClaimReqAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqClaimReqAtchMapper.java
 * @Description : 보험금청구 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.14     황보람         최초생성
 * @ 2020.05.05     최동욱         CSR-2020-0487 페이징 오류 수정
 * @ 2021.07.24     조은비         CSR-2021-0060 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqClaimReqAtchMapper")
public interface RqClaimReqAtchMapper {

	/** 보험금청구 첨부 등록 */
	void registRqClaimReqAtch(RqClaimReqAtchVO vo) throws Exception;

	/** 보험금청구 첨부 수정 */
	void modifyRqClaimReqAtch(RqClaimReqAtchVO vo) throws Exception;

	/** 보험금청구 첨부 삭제 */
	void removeRqClaimReqAtch(RqClaimReqAtchVO vo) throws Exception;

	/** 보험금청구 첨부 상세조회 */
	RqClaimReqAtchVO retrieveRqClaimReqAtch(RqClaimReqAtchVO vo) throws Exception;

	/** 보험금청구 첨부 목록조회 */
	List<?> retrieveRqClaimReqAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 보험금청구 첨부 목록 건수 */
	int retrieveRqClaimReqAtchListCnt(CmmDefaultVO searchVO);

}
