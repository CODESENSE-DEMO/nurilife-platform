package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfCommissionVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfCommissionMapper.java
 * @Description : 모집수수료 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.27     오지은         최초생성
 * @ 2018.04.18     한승우         CSR-2018-0006 조회조건 추가
 * @ 2020.01.13     정수진         CSR-2020-0827 신규 상품 대응
 * @ 2021.05.14     이정민         CSR-2021-0413 개인정보 마스킹 적용
 * @ 2023.10.06     임재현         CSR-2023-0865 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfCommissionMapper")
public interface PfCommissionMapper {

	/** 모집수수료 등록 */
	void registPfCommission(PfCommissionVO vo) throws Exception;

	/** 모집수수료 수정 */
	void modifyPfCommission(PfCommissionVO vo) throws Exception;

	/** 모집수수료 삭제 */
	void removePfCommission(PfCommissionVO vo) throws Exception;

	/** 모집수수료 상세조회 */
	PfCommissionVO retrievePfCommission(PfCommissionVO vo) throws Exception;

	/** 모집수수료 목록조회 */
	List<?> retrievePfCommissionList(CmmDefaultVO searchVO) throws Exception;

	/** 모집수수료 목록 건수 */
	int retrievePfCommissionListCnt(CmmDefaultVO searchVO);

}
