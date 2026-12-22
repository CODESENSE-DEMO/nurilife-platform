package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ed.service.EdEnrollErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : EdEnrollErrMapper.java
 * @Description : 수강신청 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     임재현         최초생성
 * @ 2022.03.11     오지은         CSR-2022-0612 예외처리 보완
 * @ 2024.04.14     신미경         CSR-2024-0893 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("edEnrollErrMapper")
public interface EdEnrollErrMapper {

	/** 수강신청 오류 등록 */
	void registEdEnrollErr(EdEnrollErrVO vo) throws Exception;

	/** 수강신청 오류 수정 */
	void modifyEdEnrollErr(EdEnrollErrVO vo) throws Exception;

	/** 수강신청 오류 삭제 */
	void removeEdEnrollErr(EdEnrollErrVO vo) throws Exception;

	/** 수강신청 오류 상세조회 */
	EdEnrollErrVO retrieveEdEnrollErr(EdEnrollErrVO vo) throws Exception;

	/** 수강신청 오류 목록조회 */
	List<?> retrieveEdEnrollErrList(CmmDefaultVO searchVO) throws Exception;

	/** 수강신청 오류 목록 건수 */
	int retrieveEdEnrollErrListCnt(CmmDefaultVO searchVO);

}
