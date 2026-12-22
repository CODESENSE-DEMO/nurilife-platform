package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.kp.service.KpRiskIndexHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : KpRiskIndexHistMapper.java
 * @Description : 리스크지표 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.08     신미경         최초생성
 * @ 2020.03.11     오지은         CSR-2020-0853 개인정보 마스킹 적용
 * @ 2021.05.23     윤태식         CSR-2021-0098 정렬순서 변경
 * @ 2021.10.07     윤태식         CSR-2021-0192 정렬순서 변경
 * @ 2024.04.28     권혁진         CSR-2024-0198 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("kpRiskIndexHistMapper")
public interface KpRiskIndexHistMapper {

	/** 리스크지표 변경이력 등록 */
	void registKpRiskIndexHist(KpRiskIndexHistVO vo) throws Exception;

	/** 리스크지표 변경이력 수정 */
	void modifyKpRiskIndexHist(KpRiskIndexHistVO vo) throws Exception;

	/** 리스크지표 변경이력 삭제 */
	void removeKpRiskIndexHist(KpRiskIndexHistVO vo) throws Exception;

	/** 리스크지표 변경이력 상세조회 */
	KpRiskIndexHistVO retrieveKpRiskIndexHist(KpRiskIndexHistVO vo) throws Exception;

	/** 리스크지표 변경이력 목록조회 */
	List<?> retrieveKpRiskIndexHistList(CmmDefaultVO searchVO) throws Exception;

	/** 리스크지표 변경이력 목록 건수 */
	int retrieveKpRiskIndexHistListCnt(CmmDefaultVO searchVO);

}
