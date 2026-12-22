package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfTargetMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfTargetMonClsMapper.java
 * @Description : 영업목표 월마감 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     황보람         최초생성
 * @ 2018.08.12     권혁진         CSR-2018-0816 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfTargetMonClsMapper")
public interface PfTargetMonClsMapper {

	/** 영업목표 월마감 등록 */
	void registPfTargetMonCls(PfTargetMonClsVO vo) throws Exception;

	/** 영업목표 월마감 수정 */
	void modifyPfTargetMonCls(PfTargetMonClsVO vo) throws Exception;

	/** 영업목표 월마감 삭제 */
	void removePfTargetMonCls(PfTargetMonClsVO vo) throws Exception;

	/** 영업목표 월마감 상세조회 */
	PfTargetMonClsVO retrievePfTargetMonCls(PfTargetMonClsVO vo) throws Exception;

	/** 영업목표 월마감 목록조회 */
	List<?> retrievePfTargetMonClsList(CmmDefaultVO searchVO) throws Exception;

	/** 영업목표 월마감 목록 건수 */
	int retrievePfTargetMonClsListCnt(CmmDefaultVO searchVO);

}
