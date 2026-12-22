package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactClaimHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactClaimHistMapper.java
 * @Description : 보험금팩트 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     정수진         최초생성
 * @ 2018.04.26     오지은         CSR-2018-0476 신규 상품 대응
 * @ 2020.09.10     오지은         CSR-2020-0156 상품 개정 반영
 * @ 2021.10.16     권혁진         CSR-2021-0692 불필요 로그 정리
 * @ 2022.10.24     조은비         CSR-2022-0864 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactClaimHistMapper")
public interface FtFactClaimHistMapper {

	/** 보험금팩트 변경이력 등록 */
	void registFtFactClaimHist(FtFactClaimHistVO vo) throws Exception;

	/** 보험금팩트 변경이력 수정 */
	void modifyFtFactClaimHist(FtFactClaimHistVO vo) throws Exception;

	/** 보험금팩트 변경이력 삭제 */
	void removeFtFactClaimHist(FtFactClaimHistVO vo) throws Exception;

	/** 보험금팩트 변경이력 상세조회 */
	FtFactClaimHistVO retrieveFtFactClaimHist(FtFactClaimHistVO vo) throws Exception;

	/** 보험금팩트 변경이력 목록조회 */
	List<?> retrieveFtFactClaimHistList(CmmDefaultVO searchVO) throws Exception;

	/** 보험금팩트 변경이력 목록 건수 */
	int retrieveFtFactClaimHistListCnt(CmmDefaultVO searchVO);

}
