package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqSurrenderReqMapper.java
 * @Description : 해약신청 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     서준호         최초생성
 * @ 2024.02.20     황보람         CSR-2024-0503 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqSurrenderReqMapper")
public interface RqSurrenderReqMapper {

	/** 해약신청 등록 */
	void registRqSurrenderReq(RqSurrenderReqVO vo) throws Exception;

	/** 해약신청 수정 */
	void modifyRqSurrenderReq(RqSurrenderReqVO vo) throws Exception;

	/** 해약신청 삭제 */
	void removeRqSurrenderReq(RqSurrenderReqVO vo) throws Exception;

	/** 해약신청 상세조회 */
	RqSurrenderReqVO retrieveRqSurrenderReq(RqSurrenderReqVO vo) throws Exception;

	/** 해약신청 목록조회 */
	List<?> retrieveRqSurrenderReqList(CmmDefaultVO searchVO) throws Exception;

	/** 해약신청 목록 건수 */
	int retrieveRqSurrenderReqListCnt(CmmDefaultVO searchVO);

}
