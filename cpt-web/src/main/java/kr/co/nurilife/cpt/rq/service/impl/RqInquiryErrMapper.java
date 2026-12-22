package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqInquiryErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqInquiryErrMapper.java
 * @Description : 온라인문의 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     장혜린         최초생성
 * @ 2021.12.17     정수진         CSR-2021-0021 화면 항목 변경
 * @ 2024.06.26     신미경         CSR-2024-0482 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqInquiryErrMapper")
public interface RqInquiryErrMapper {

	/** 온라인문의 오류 등록 */
	void registRqInquiryErr(RqInquiryErrVO vo) throws Exception;

	/** 온라인문의 오류 수정 */
	void modifyRqInquiryErr(RqInquiryErrVO vo) throws Exception;

	/** 온라인문의 오류 삭제 */
	void removeRqInquiryErr(RqInquiryErrVO vo) throws Exception;

	/** 온라인문의 오류 상세조회 */
	RqInquiryErrVO retrieveRqInquiryErr(RqInquiryErrVO vo) throws Exception;

	/** 온라인문의 오류 목록조회 */
	List<?> retrieveRqInquiryErrList(CmmDefaultVO searchVO) throws Exception;

	/** 온라인문의 오류 목록 건수 */
	int retrieveRqInquiryErrListCnt(CmmDefaultVO searchVO);

}
