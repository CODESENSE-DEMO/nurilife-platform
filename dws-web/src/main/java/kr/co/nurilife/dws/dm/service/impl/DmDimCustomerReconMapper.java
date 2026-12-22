package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dm.service.DmDimCustomerReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DmDimCustomerReconMapper.java
 * @Description : 고객차원 대사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     황보람         최초생성
 * @ 2020.05.24     정수진         CSR-2020-0828 정렬순서 변경
 * @ 2020.11.24     황보람         CSR-2020-0619 개인정보 마스킹 적용
 * @ 2022.06.03     장혜린         CSR-2022-0748 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dmDimCustomerReconMapper")
public interface DmDimCustomerReconMapper {

	/** 고객차원 대사 등록 */
	void registDmDimCustomerRecon(DmDimCustomerReconVO vo) throws Exception;

	/** 고객차원 대사 수정 */
	void modifyDmDimCustomerRecon(DmDimCustomerReconVO vo) throws Exception;

	/** 고객차원 대사 삭제 */
	void removeDmDimCustomerRecon(DmDimCustomerReconVO vo) throws Exception;

	/** 고객차원 대사 상세조회 */
	DmDimCustomerReconVO retrieveDmDimCustomerRecon(DmDimCustomerReconVO vo) throws Exception;

	/** 고객차원 대사 목록조회 */
	List<?> retrieveDmDimCustomerReconList(CmmDefaultVO searchVO) throws Exception;

	/** 고객차원 대사 목록 건수 */
	int retrieveDmDimCustomerReconListCnt(CmmDefaultVO searchVO);

}
