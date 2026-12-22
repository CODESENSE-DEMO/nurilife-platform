package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactClaimReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactClaimReconMapper.java
 * @Description : 보험금팩트 대사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.09     황보람         최초생성
 * @ 2019.04.18     최동욱         CSR-2019-0414 조회조건 추가
 * @ 2019.10.27     서준호         CSR-2019-0095 개인정보 마스킹 적용
 * @ 2020.12.26     윤태식         CSR-2020-0325 차세대 전환 대응
 * @ 2021.06.07     이정민         CSR-2021-0859 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactClaimReconMapper")
public interface FtFactClaimReconMapper {

	/** 보험금팩트 대사 등록 */
	void registFtFactClaimRecon(FtFactClaimReconVO vo) throws Exception;

	/** 보험금팩트 대사 수정 */
	void modifyFtFactClaimRecon(FtFactClaimReconVO vo) throws Exception;

	/** 보험금팩트 대사 삭제 */
	void removeFtFactClaimRecon(FtFactClaimReconVO vo) throws Exception;

	/** 보험금팩트 대사 상세조회 */
	FtFactClaimReconVO retrieveFtFactClaimRecon(FtFactClaimReconVO vo) throws Exception;

	/** 보험금팩트 대사 목록조회 */
	List<?> retrieveFtFactClaimReconList(CmmDefaultVO searchVO) throws Exception;

	/** 보험금팩트 대사 목록 건수 */
	int retrieveFtFactClaimReconListCnt(CmmDefaultVO searchVO);

}
