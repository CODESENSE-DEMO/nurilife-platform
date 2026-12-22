package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dm.service.DmDimProductVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DmDimProductMapper.java
 * @Description : 상품차원 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     신미경         최초생성
 * @ 2022.07.06     권혁진         CSR-2022-0600 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dmDimProductMapper")
public interface DmDimProductMapper {

	/** 상품차원 등록 */
	void registDmDimProduct(DmDimProductVO vo) throws Exception;

	/** 상품차원 수정 */
	void modifyDmDimProduct(DmDimProductVO vo) throws Exception;

	/** 상품차원 삭제 */
	void removeDmDimProduct(DmDimProductVO vo) throws Exception;

	/** 상품차원 상세조회 */
	DmDimProductVO retrieveDmDimProduct(DmDimProductVO vo) throws Exception;

	/** 상품차원 목록조회 */
	List<?> retrieveDmDimProductList(CmmDefaultVO searchVO) throws Exception;

	/** 상품차원 목록 건수 */
	int retrieveDmDimProductListCnt(CmmDefaultVO searchVO);

}
