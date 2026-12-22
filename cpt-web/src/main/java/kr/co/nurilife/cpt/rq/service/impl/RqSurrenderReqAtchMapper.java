package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqSurrenderReqAtchMapper.java
 * @Description : 해약신청 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     김성훈         최초생성
 * @ 2020.02.13     신미경         CSR-2020-0053 개인정보 마스킹 적용
 * @ 2020.08.07     윤태식         CSR-2020-0083 운영 오류 수정
 * @ 2023.09.20     권혁진         CSR-2023-0729 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqSurrenderReqAtchMapper")
public interface RqSurrenderReqAtchMapper {

	/** 해약신청 첨부 등록 */
	void registRqSurrenderReqAtch(RqSurrenderReqAtchVO vo) throws Exception;

	/** 해약신청 첨부 수정 */
	void modifyRqSurrenderReqAtch(RqSurrenderReqAtchVO vo) throws Exception;

	/** 해약신청 첨부 삭제 */
	void removeRqSurrenderReqAtch(RqSurrenderReqAtchVO vo) throws Exception;

	/** 해약신청 첨부 상세조회 */
	RqSurrenderReqAtchVO retrieveRqSurrenderReqAtch(RqSurrenderReqAtchVO vo) throws Exception;

	/** 해약신청 첨부 목록조회 */
	List<?> retrieveRqSurrenderReqAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 해약신청 첨부 목록 건수 */
	int retrieveRqSurrenderReqAtchListCnt(CmmDefaultVO searchVO);

}
