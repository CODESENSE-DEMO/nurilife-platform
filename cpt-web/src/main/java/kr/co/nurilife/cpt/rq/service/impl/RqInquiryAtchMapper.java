package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqInquiryAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqInquiryAtchMapper.java
 * @Description : 온라인문의 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     서준호         최초생성
 * @ 2022.04.17     박지영         CSR-2022-0287 불필요 로그 정리
 * @ 2023.08.07     오지은         CSR-2023-0263 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqInquiryAtchMapper")
public interface RqInquiryAtchMapper {

	/** 온라인문의 첨부 등록 */
	void registRqInquiryAtch(RqInquiryAtchVO vo) throws Exception;

	/** 온라인문의 첨부 수정 */
	void modifyRqInquiryAtch(RqInquiryAtchVO vo) throws Exception;

	/** 온라인문의 첨부 삭제 */
	void removeRqInquiryAtch(RqInquiryAtchVO vo) throws Exception;

	/** 온라인문의 첨부 상세조회 */
	RqInquiryAtchVO retrieveRqInquiryAtch(RqInquiryAtchVO vo) throws Exception;

	/** 온라인문의 첨부 목록조회 */
	List<?> retrieveRqInquiryAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 온라인문의 첨부 목록 건수 */
	int retrieveRqInquiryAtchListCnt(CmmDefaultVO searchVO);

}
