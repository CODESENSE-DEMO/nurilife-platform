package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqSurrenderReqHistMapper.java
 * @Description : 해약신청 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     장혜린         최초생성
 * @ 2021.06.17     윤태식         CSR-2021-0725 조회조건 추가
 * @ 2021.09.18     임재현         CSR-2021-0087 화면 항목 변경
 * @ 2024.05.25     강민호         CSR-2024-0491 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqSurrenderReqHistMapper")
public interface RqSurrenderReqHistMapper {

	/** 해약신청 변경이력 등록 */
	void registRqSurrenderReqHist(RqSurrenderReqHistVO vo) throws Exception;

	/** 해약신청 변경이력 수정 */
	void modifyRqSurrenderReqHist(RqSurrenderReqHistVO vo) throws Exception;

	/** 해약신청 변경이력 삭제 */
	void removeRqSurrenderReqHist(RqSurrenderReqHistVO vo) throws Exception;

	/** 해약신청 변경이력 상세조회 */
	RqSurrenderReqHistVO retrieveRqSurrenderReqHist(RqSurrenderReqHistVO vo) throws Exception;

	/** 해약신청 변경이력 목록조회 */
	List<?> retrieveRqSurrenderReqHistList(CmmDefaultVO searchVO) throws Exception;

	/** 해약신청 변경이력 목록 건수 */
	int retrieveRqSurrenderReqHistListCnt(CmmDefaultVO searchVO);

}
