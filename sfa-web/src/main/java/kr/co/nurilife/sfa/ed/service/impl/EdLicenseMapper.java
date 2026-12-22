package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ed.service.EdLicenseVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : EdLicenseMapper.java
 * @Description : 판매자격 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.13     권혁진         최초생성
 * @ 2018.10.14     임재현         CSR-2018-0600 금감원 지적사항 반영
 * @ 2023.06.16     박지영         CSR-2023-0496 금감원 지적사항 반영
 * @ 2024.08.28     서준호         CSR-2024-0138 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("edLicenseMapper")
public interface EdLicenseMapper {

	/** 판매자격 등록 */
	void registEdLicense(EdLicenseVO vo) throws Exception;

	/** 판매자격 수정 */
	void modifyEdLicense(EdLicenseVO vo) throws Exception;

	/** 판매자격 삭제 */
	void removeEdLicense(EdLicenseVO vo) throws Exception;

	/** 판매자격 상세조회 */
	EdLicenseVO retrieveEdLicense(EdLicenseVO vo) throws Exception;

	/** 판매자격 목록조회 */
	List<?> retrieveEdLicenseList(CmmDefaultVO searchVO) throws Exception;

	/** 판매자격 목록 건수 */
	int retrieveEdLicenseListCnt(CmmDefaultVO searchVO);

}
