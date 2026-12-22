package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfCommissionMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfCommissionMonClsMapper.java
 * @Description : 모집수수료 월마감 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     오지은         최초생성
 * @ 2017.06.16     임재현         CSR-2017-0582 검색조건 기본값 변경
 * @ 2018.10.19     장혜린         CSR-2018-0506 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfCommissionMonClsMapper")
public interface PfCommissionMonClsMapper {

	/** 모집수수료 월마감 등록 */
	void registPfCommissionMonCls(PfCommissionMonClsVO vo) throws Exception;

	/** 모집수수료 월마감 수정 */
	void modifyPfCommissionMonCls(PfCommissionMonClsVO vo) throws Exception;

	/** 모집수수료 월마감 삭제 */
	void removePfCommissionMonCls(PfCommissionMonClsVO vo) throws Exception;

	/** 모집수수료 월마감 상세조회 */
	PfCommissionMonClsVO retrievePfCommissionMonCls(PfCommissionMonClsVO vo) throws Exception;

	/** 모집수수료 월마감 목록조회 */
	List<?> retrievePfCommissionMonClsList(CmmDefaultVO searchVO) throws Exception;

	/** 모집수수료 월마감 목록 건수 */
	int retrievePfCommissionMonClsListCnt(CmmDefaultVO searchVO);

}
