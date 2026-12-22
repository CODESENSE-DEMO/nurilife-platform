package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqSurrenderReqAprvMapper.java
 * @Description : 해약신청 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     강민호         최초생성
 * @ 2019.05.11     장혜린         CSR-2019-0847 운영 오류 수정
 * @ 2022.06.07     윤태식         CSR-2022-0673 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqSurrenderReqAprvMapper")
public interface RqSurrenderReqAprvMapper {

	/** 해약신청 결재 등록 */
	void registRqSurrenderReqAprv(RqSurrenderReqAprvVO vo) throws Exception;

	/** 해약신청 결재 수정 */
	void modifyRqSurrenderReqAprv(RqSurrenderReqAprvVO vo) throws Exception;

	/** 해약신청 결재 삭제 */
	void removeRqSurrenderReqAprv(RqSurrenderReqAprvVO vo) throws Exception;

	/** 해약신청 결재 상세조회 */
	RqSurrenderReqAprvVO retrieveRqSurrenderReqAprv(RqSurrenderReqAprvVO vo) throws Exception;

	/** 해약신청 결재 목록조회 */
	List<?> retrieveRqSurrenderReqAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 해약신청 결재 목록 건수 */
	int retrieveRqSurrenderReqAprvListCnt(CmmDefaultVO searchVO);

}
