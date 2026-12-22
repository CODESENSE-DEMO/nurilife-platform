package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ed.service.EdEnrollNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : EdEnrollNotiMapper.java
 * @Description : 수강신청 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     강민호         최초생성
 * @ 2019.03.02     임재현         CSR-2019-0323 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("edEnrollNotiMapper")
public interface EdEnrollNotiMapper {

	/** 수강신청 통지 등록 */
	void registEdEnrollNoti(EdEnrollNotiVO vo) throws Exception;

	/** 수강신청 통지 수정 */
	void modifyEdEnrollNoti(EdEnrollNotiVO vo) throws Exception;

	/** 수강신청 통지 삭제 */
	void removeEdEnrollNoti(EdEnrollNotiVO vo) throws Exception;

	/** 수강신청 통지 상세조회 */
	EdEnrollNotiVO retrieveEdEnrollNoti(EdEnrollNotiVO vo) throws Exception;

	/** 수강신청 통지 목록조회 */
	List<?> retrieveEdEnrollNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 수강신청 통지 목록 건수 */
	int retrieveEdEnrollNotiListCnt(CmmDefaultVO searchVO);

}
