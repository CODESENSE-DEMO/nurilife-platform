package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dm.service.DmDimCustomerVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DmDimCustomerMapper.java
 * @Description : 고객차원 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     강민호         최초생성
 * @ 2018.08.12     한승우         CSR-2018-0383 상품 개정 반영
 * @ 2020.09.11     서준호         CSR-2020-0259 차세대 전환 대응
 * @ 2023.08.24     최동욱         CSR-2023-0199 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dmDimCustomerMapper")
public interface DmDimCustomerMapper {

	/** 고객차원 등록 */
	void registDmDimCustomer(DmDimCustomerVO vo) throws Exception;

	/** 고객차원 수정 */
	void modifyDmDimCustomer(DmDimCustomerVO vo) throws Exception;

	/** 고객차원 삭제 */
	void removeDmDimCustomer(DmDimCustomerVO vo) throws Exception;

	/** 고객차원 상세조회 */
	DmDimCustomerVO retrieveDmDimCustomer(DmDimCustomerVO vo) throws Exception;

	/** 고객차원 목록조회 */
	List<?> retrieveDmDimCustomerList(CmmDefaultVO searchVO) throws Exception;

	/** 고객차원 목록 건수 */
	int retrieveDmDimCustomerListCnt(CmmDefaultVO searchVO);

}
