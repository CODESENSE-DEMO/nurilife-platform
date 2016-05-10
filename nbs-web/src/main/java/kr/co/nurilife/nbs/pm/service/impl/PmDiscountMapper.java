package kr.co.nurilife.nbs.pm.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pm.service.PmDiscountVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PmDiscountMapper.java
 * @Description : 할인 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.06     한승우         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2016.05.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pmDiscountMapper")
public interface PmDiscountMapper {

	/** 할인 등록 */
	void registPmDiscount(PmDiscountVO vo) throws Exception;

	/** 할인 수정 */
	void modifyPmDiscount(PmDiscountVO vo) throws Exception;

	/** 할인 삭제 */
	void removePmDiscount(PmDiscountVO vo) throws Exception;

	/** 할인 상세조회 */
	PmDiscountVO retrievePmDiscount(PmDiscountVO vo) throws Exception;

	/** 할인 목록조회 */
	List<?> retrievePmDiscountList(CmmDefaultVO searchVO) throws Exception;

	/** 할인 목록 건수 */
	int retrievePmDiscountListCnt(CmmDefaultVO searchVO);

}
