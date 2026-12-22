package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqInquiryVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqInquiryMapper.java
 * @Description : 온라인문의 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.25     조은비         최초생성
 * @ 2021.07.17     강민호         CSR-2021-0298 화면 항목 변경
 * @ 2022.12.14     신미경         CSR-2022-0004 개인정보 마스킹 적용
 * @ 2023.04.02     정수진         CSR-2023-0723 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqInquiryMapper")
public interface RqInquiryMapper {

	/** 온라인문의 등록 */
	void registRqInquiry(RqInquiryVO vo) throws Exception;

	/** 온라인문의 수정 */
	void modifyRqInquiry(RqInquiryVO vo) throws Exception;

	/** 온라인문의 삭제 */
	void removeRqInquiry(RqInquiryVO vo) throws Exception;

	/** 온라인문의 상세조회 */
	RqInquiryVO retrieveRqInquiry(RqInquiryVO vo) throws Exception;

	/** 온라인문의 목록조회 */
	List<?> retrieveRqInquiryList(CmmDefaultVO searchVO) throws Exception;

	/** 온라인문의 목록 건수 */
	int retrieveRqInquiryListCnt(CmmDefaultVO searchVO);

}
