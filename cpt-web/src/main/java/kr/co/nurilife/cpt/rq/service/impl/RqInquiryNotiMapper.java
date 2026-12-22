package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqInquiryNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqInquiryNotiMapper.java
 * @Description : 온라인문의 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.16     이정민         최초생성
 * @ 2020.10.13     이정민         CSR-2020-0320 페이징 오류 수정
 * @ 2024.04.21     조은비         CSR-2024-0194 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqInquiryNotiMapper")
public interface RqInquiryNotiMapper {

	/** 온라인문의 통지 등록 */
	void registRqInquiryNoti(RqInquiryNotiVO vo) throws Exception;

	/** 온라인문의 통지 수정 */
	void modifyRqInquiryNoti(RqInquiryNotiVO vo) throws Exception;

	/** 온라인문의 통지 삭제 */
	void removeRqInquiryNoti(RqInquiryNotiVO vo) throws Exception;

	/** 온라인문의 통지 상세조회 */
	RqInquiryNotiVO retrieveRqInquiryNoti(RqInquiryNotiVO vo) throws Exception;

	/** 온라인문의 통지 목록조회 */
	List<?> retrieveRqInquiryNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 온라인문의 통지 목록 건수 */
	int retrieveRqInquiryNotiListCnt(CmmDefaultVO searchVO);

}
