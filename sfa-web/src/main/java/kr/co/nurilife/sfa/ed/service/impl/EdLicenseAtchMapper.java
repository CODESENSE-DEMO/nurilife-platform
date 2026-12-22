package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ed.service.EdLicenseAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : EdLicenseAtchMapper.java
 * @Description : 판매자격 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.19     황보람         최초생성
 * @ 2024.11.15     정수진         CSR-2024-0024 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("edLicenseAtchMapper")
public interface EdLicenseAtchMapper {

	/** 판매자격 첨부 등록 */
	void registEdLicenseAtch(EdLicenseAtchVO vo) throws Exception;

	/** 판매자격 첨부 수정 */
	void modifyEdLicenseAtch(EdLicenseAtchVO vo) throws Exception;

	/** 판매자격 첨부 삭제 */
	void removeEdLicenseAtch(EdLicenseAtchVO vo) throws Exception;

	/** 판매자격 첨부 상세조회 */
	EdLicenseAtchVO retrieveEdLicenseAtch(EdLicenseAtchVO vo) throws Exception;

	/** 판매자격 첨부 목록조회 */
	List<?> retrieveEdLicenseAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 판매자격 첨부 목록 건수 */
	int retrieveEdLicenseAtchListCnt(CmmDefaultVO searchVO);

}
