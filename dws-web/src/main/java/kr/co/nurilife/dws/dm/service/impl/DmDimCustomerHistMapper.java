package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dm.service.DmDimCustomerHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DmDimCustomerHistMapper.java
 * @Description : 고객차원 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.25     김성훈         최초생성
 * @ 2020.11.21     장혜린         CSR-2020-0325 권한 체크 추가
 * @ 2024.06.26     권혁진         CSR-2024-0497 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dmDimCustomerHistMapper")
public interface DmDimCustomerHistMapper {

	/** 고객차원 변경이력 등록 */
	void registDmDimCustomerHist(DmDimCustomerHistVO vo) throws Exception;

	/** 고객차원 변경이력 수정 */
	void modifyDmDimCustomerHist(DmDimCustomerHistVO vo) throws Exception;

	/** 고객차원 변경이력 삭제 */
	void removeDmDimCustomerHist(DmDimCustomerHistVO vo) throws Exception;

	/** 고객차원 변경이력 상세조회 */
	DmDimCustomerHistVO retrieveDmDimCustomerHist(DmDimCustomerHistVO vo) throws Exception;

	/** 고객차원 변경이력 목록조회 */
	List<?> retrieveDmDimCustomerHistList(CmmDefaultVO searchVO) throws Exception;

	/** 고객차원 변경이력 목록 건수 */
	int retrieveDmDimCustomerHistListCnt(CmmDefaultVO searchVO);

}
