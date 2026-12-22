package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqInquiryHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqInquiryHistMapper.java
 * @Description : 온라인문의 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     강민호         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqInquiryHistMapper")
public interface RqInquiryHistMapper {

	/** 온라인문의 변경이력 등록 */
	void registRqInquiryHist(RqInquiryHistVO vo) throws Exception;

	/** 온라인문의 변경이력 수정 */
	void modifyRqInquiryHist(RqInquiryHistVO vo) throws Exception;

	/** 온라인문의 변경이력 삭제 */
	void removeRqInquiryHist(RqInquiryHistVO vo) throws Exception;

	/** 온라인문의 변경이력 상세조회 */
	RqInquiryHistVO retrieveRqInquiryHist(RqInquiryHistVO vo) throws Exception;

	/** 온라인문의 변경이력 목록조회 */
	List<?> retrieveRqInquiryHistList(CmmDefaultVO searchVO) throws Exception;

	/** 온라인문의 변경이력 목록 건수 */
	int retrieveRqInquiryHistListCnt(CmmDefaultVO searchVO);

}
