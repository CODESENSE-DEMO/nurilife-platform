package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ld.service.LdLeadNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : LdLeadNotiMapper.java
 * @Description : 가망고객 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.08     장혜린         최초생성
 * @ 2021.10.22     장혜린         CSR-2021-0334 운영 오류 수정
 * @ 2022.06.25     오지은         CSR-2022-0297 상품 개정 반영
 * @ 2022.08.27     한승우         CSR-2022-0806 개인정보 마스킹 적용
 * @ 2024.08.23     이정민         CSR-2024-0078 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ldLeadNotiMapper")
public interface LdLeadNotiMapper {

	/** 가망고객 통지 등록 */
	void registLdLeadNoti(LdLeadNotiVO vo) throws Exception;

	/** 가망고객 통지 수정 */
	void modifyLdLeadNoti(LdLeadNotiVO vo) throws Exception;

	/** 가망고객 통지 삭제 */
	void removeLdLeadNoti(LdLeadNotiVO vo) throws Exception;

	/** 가망고객 통지 상세조회 */
	LdLeadNotiVO retrieveLdLeadNoti(LdLeadNotiVO vo) throws Exception;

	/** 가망고객 통지 목록조회 */
	List<?> retrieveLdLeadNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 가망고객 통지 목록 건수 */
	int retrieveLdLeadNotiListCnt(CmmDefaultVO searchVO);

}
