package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactClaimMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactClaimMonClsMapper.java
 * @Description : 보험금팩트 월마감 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.02     최동욱         최초생성
 * @ 2019.07.13     박지영         CSR-2019-0411 정렬순서 변경
 * @ 2022.12.18     권혁진         CSR-2022-0008 금감원 지적사항 반영
 * @ 2024.11.08     서준호         CSR-2024-0115 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactClaimMonClsMapper")
public interface FtFactClaimMonClsMapper {

	/** 보험금팩트 월마감 등록 */
	void registFtFactClaimMonCls(FtFactClaimMonClsVO vo) throws Exception;

	/** 보험금팩트 월마감 수정 */
	void modifyFtFactClaimMonCls(FtFactClaimMonClsVO vo) throws Exception;

	/** 보험금팩트 월마감 삭제 */
	void removeFtFactClaimMonCls(FtFactClaimMonClsVO vo) throws Exception;

	/** 보험금팩트 월마감 상세조회 */
	FtFactClaimMonClsVO retrieveFtFactClaimMonCls(FtFactClaimMonClsVO vo) throws Exception;

	/** 보험금팩트 월마감 목록조회 */
	List<?> retrieveFtFactClaimMonClsList(CmmDefaultVO searchVO) throws Exception;

	/** 보험금팩트 월마감 목록 건수 */
	int retrieveFtFactClaimMonClsListCnt(CmmDefaultVO searchVO);

}
