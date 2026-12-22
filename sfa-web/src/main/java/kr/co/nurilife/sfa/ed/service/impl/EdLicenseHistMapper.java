package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ed.service.EdLicenseHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : EdLicenseHistMapper.java
 * @Description : 판매자격 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     권혁진         최초생성
 * @ 2017.12.07     윤태식         CSR-2017-0476 정렬순서 변경
 * @ 2018.03.17     한승우         CSR-2018-0173 예외처리 보완
 * @ 2018.10.05     이정민         CSR-2018-0523 개인정보 마스킹 적용
 * @ 2021.05.11     최동욱         CSR-2021-0567 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("edLicenseHistMapper")
public interface EdLicenseHistMapper {

	/** 판매자격 변경이력 등록 */
	void registEdLicenseHist(EdLicenseHistVO vo) throws Exception;

	/** 판매자격 변경이력 수정 */
	void modifyEdLicenseHist(EdLicenseHistVO vo) throws Exception;

	/** 판매자격 변경이력 삭제 */
	void removeEdLicenseHist(EdLicenseHistVO vo) throws Exception;

	/** 판매자격 변경이력 상세조회 */
	EdLicenseHistVO retrieveEdLicenseHist(EdLicenseHistVO vo) throws Exception;

	/** 판매자격 변경이력 목록조회 */
	List<?> retrieveEdLicenseHistList(CmmDefaultVO searchVO) throws Exception;

	/** 판매자격 변경이력 목록 건수 */
	int retrieveEdLicenseHistListCnt(CmmDefaultVO searchVO);

}
