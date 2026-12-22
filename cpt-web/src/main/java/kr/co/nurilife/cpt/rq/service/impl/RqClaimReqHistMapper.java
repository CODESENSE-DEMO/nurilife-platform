package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqClaimReqHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqClaimReqHistMapper.java
 * @Description : 보험금청구 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.04     강민호         최초생성
 * @ 2020.08.02     박지영         CSR-2020-0658 차세대 전환 대응
 * @ 2020.09.12     정수진         CSR-2020-0204 컬럼 추가에 따른 수정
 * @ 2024.10.06     윤태식         CSR-2024-0029 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqClaimReqHistMapper")
public interface RqClaimReqHistMapper {

	/** 보험금청구 변경이력 등록 */
	void registRqClaimReqHist(RqClaimReqHistVO vo) throws Exception;

	/** 보험금청구 변경이력 수정 */
	void modifyRqClaimReqHist(RqClaimReqHistVO vo) throws Exception;

	/** 보험금청구 변경이력 삭제 */
	void removeRqClaimReqHist(RqClaimReqHistVO vo) throws Exception;

	/** 보험금청구 변경이력 상세조회 */
	RqClaimReqHistVO retrieveRqClaimReqHist(RqClaimReqHistVO vo) throws Exception;

	/** 보험금청구 변경이력 목록조회 */
	List<?> retrieveRqClaimReqHistList(CmmDefaultVO searchVO) throws Exception;

	/** 보험금청구 변경이력 목록 건수 */
	int retrieveRqClaimReqHistListCnt(CmmDefaultVO searchVO);

}
