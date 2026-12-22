package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dm.service.DmDimProductHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DmDimProductHistMapper.java
 * @Description : 상품차원 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.11     서준호         최초생성
 * @ 2022.06.28     장혜린         CSR-2022-0467 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dmDimProductHistMapper")
public interface DmDimProductHistMapper {

	/** 상품차원 변경이력 등록 */
	void registDmDimProductHist(DmDimProductHistVO vo) throws Exception;

	/** 상품차원 변경이력 수정 */
	void modifyDmDimProductHist(DmDimProductHistVO vo) throws Exception;

	/** 상품차원 변경이력 삭제 */
	void removeDmDimProductHist(DmDimProductHistVO vo) throws Exception;

	/** 상품차원 변경이력 상세조회 */
	DmDimProductHistVO retrieveDmDimProductHist(DmDimProductHistVO vo) throws Exception;

	/** 상품차원 변경이력 목록조회 */
	List<?> retrieveDmDimProductHistList(CmmDefaultVO searchVO) throws Exception;

	/** 상품차원 변경이력 목록 건수 */
	int retrieveDmDimProductHistListCnt(CmmDefaultVO searchVO);

}
