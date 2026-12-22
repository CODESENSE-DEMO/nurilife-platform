package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ed.service.EdLicenseNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : EdLicenseNotiMapper.java
 * @Description : 판매자격 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     권혁진         최초생성
 * @ 2018.05.04     김성훈         CSR-2018-0657 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("edLicenseNotiMapper")
public interface EdLicenseNotiMapper {

	/** 판매자격 통지 등록 */
	void registEdLicenseNoti(EdLicenseNotiVO vo) throws Exception;

	/** 판매자격 통지 수정 */
	void modifyEdLicenseNoti(EdLicenseNotiVO vo) throws Exception;

	/** 판매자격 통지 삭제 */
	void removeEdLicenseNoti(EdLicenseNotiVO vo) throws Exception;

	/** 판매자격 통지 상세조회 */
	EdLicenseNotiVO retrieveEdLicenseNoti(EdLicenseNotiVO vo) throws Exception;

	/** 판매자격 통지 목록조회 */
	List<?> retrieveEdLicenseNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 판매자격 통지 목록 건수 */
	int retrieveEdLicenseNotiListCnt(CmmDefaultVO searchVO);

}
