package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactContractMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactContractMonClsMapper.java
 * @Description : 계약팩트 월마감 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.09     강민호         최초생성
 * @ 2018.01.20     오지은         CSR-2018-0775 신규 상품 대응
 * @ 2020.12.10     강민호         CSR-2020-0895 검색조건 기본값 변경
 * @ 2023.10.18     한승우         CSR-2023-0120 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactContractMonClsMapper")
public interface FtFactContractMonClsMapper {

	/** 계약팩트 월마감 등록 */
	void registFtFactContractMonCls(FtFactContractMonClsVO vo) throws Exception;

	/** 계약팩트 월마감 수정 */
	void modifyFtFactContractMonCls(FtFactContractMonClsVO vo) throws Exception;

	/** 계약팩트 월마감 삭제 */
	void removeFtFactContractMonCls(FtFactContractMonClsVO vo) throws Exception;

	/** 계약팩트 월마감 상세조회 */
	FtFactContractMonClsVO retrieveFtFactContractMonCls(FtFactContractMonClsVO vo) throws Exception;

	/** 계약팩트 월마감 목록조회 */
	List<?> retrieveFtFactContractMonClsList(CmmDefaultVO searchVO) throws Exception;

	/** 계약팩트 월마감 목록 건수 */
	int retrieveFtFactContractMonClsListCnt(CmmDefaultVO searchVO);

}
