package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactPremiumMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactPremiumMonClsMapper.java
 * @Description : 수입보험료팩트 월마감 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.27     신미경         최초생성
 * @ 2018.02.01     서준호         CSR-2018-0544 컬럼 추가에 따른 수정
 * @ 2022.11.12     박지영         CSR-2022-0823 불필요 로그 정리
 * @ 2024.02.03     박지영         CSR-2024-0427 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactPremiumMonClsMapper")
public interface FtFactPremiumMonClsMapper {

	/** 수입보험료팩트 월마감 등록 */
	void registFtFactPremiumMonCls(FtFactPremiumMonClsVO vo) throws Exception;

	/** 수입보험료팩트 월마감 수정 */
	void modifyFtFactPremiumMonCls(FtFactPremiumMonClsVO vo) throws Exception;

	/** 수입보험료팩트 월마감 삭제 */
	void removeFtFactPremiumMonCls(FtFactPremiumMonClsVO vo) throws Exception;

	/** 수입보험료팩트 월마감 상세조회 */
	FtFactPremiumMonClsVO retrieveFtFactPremiumMonCls(FtFactPremiumMonClsVO vo) throws Exception;

	/** 수입보험료팩트 월마감 목록조회 */
	List<?> retrieveFtFactPremiumMonClsList(CmmDefaultVO searchVO) throws Exception;

	/** 수입보험료팩트 월마감 목록 건수 */
	int retrieveFtFactPremiumMonClsListCnt(CmmDefaultVO searchVO);

}
