package kr.co.nurilife.nbs.ag.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.ag.service.AgCommissionVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AgCommissionMapper.java
 * @Description : 수수료 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.13     임재현         최초생성
 * @ 2017.03.06     권혁진         CSR-2017-0394 금감원 지적사항 반영
 * @ 2017.04.02     신미경         CSR-2017-0338 예외처리 보완
 * @ 2019.11.15     장혜린         CSR-2019-0314 컬럼 추가에 따른 수정
 * @ 2022.09.09     권혁진         CSR-2022-0682 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 신계약시스템 구축 TF (임재현)
 * @since 2016.05.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("agCommissionMapper")
public interface AgCommissionMapper {

	/** 수수료 등록 */
	void registAgCommission(AgCommissionVO vo) throws Exception;

	/** 수수료 수정 */
	void modifyAgCommission(AgCommissionVO vo) throws Exception;

	/** 수수료 삭제 */
	void removeAgCommission(AgCommissionVO vo) throws Exception;

	/** 수수료 상세조회 */
	AgCommissionVO retrieveAgCommission(AgCommissionVO vo) throws Exception;

	/** 수수료 목록조회 */
	List<?> retrieveAgCommissionList(CmmDefaultVO searchVO) throws Exception;

	/** 수수료 목록 건수 */
	int retrieveAgCommissionListCnt(CmmDefaultVO searchVO);

}
