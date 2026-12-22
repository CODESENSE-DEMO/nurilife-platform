package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.kp.service.KpKpiMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : KpKpiMonClsMapper.java
 * @Description : 핵심지표 월마감 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.16     한승우         최초생성
 * @ 2019.04.11     윤태식         CSR-2019-0554 페이징 오류 수정
 * @ 2019.06.27     황보람         CSR-2019-0341 정렬순서 변경
 * @ 2024.07.04     신미경         CSR-2024-0554 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("kpKpiMonClsMapper")
public interface KpKpiMonClsMapper {

	/** 핵심지표 월마감 등록 */
	void registKpKpiMonCls(KpKpiMonClsVO vo) throws Exception;

	/** 핵심지표 월마감 수정 */
	void modifyKpKpiMonCls(KpKpiMonClsVO vo) throws Exception;

	/** 핵심지표 월마감 삭제 */
	void removeKpKpiMonCls(KpKpiMonClsVO vo) throws Exception;

	/** 핵심지표 월마감 상세조회 */
	KpKpiMonClsVO retrieveKpKpiMonCls(KpKpiMonClsVO vo) throws Exception;

	/** 핵심지표 월마감 목록조회 */
	List<?> retrieveKpKpiMonClsList(CmmDefaultVO searchVO) throws Exception;

	/** 핵심지표 월마감 목록 건수 */
	int retrieveKpKpiMonClsListCnt(CmmDefaultVO searchVO);

}
