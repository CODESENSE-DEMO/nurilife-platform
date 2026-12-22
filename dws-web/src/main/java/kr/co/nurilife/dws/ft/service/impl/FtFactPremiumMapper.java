package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactPremiumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactPremiumMapper.java
 * @Description : 수입보험료팩트 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.12     한승우         최초생성
 * @ 2019.08.24     신미경         CSR-2019-0361 개인정보 마스킹 적용
 * @ 2021.06.27     한승우         CSR-2021-0722 금감원 지적사항 반영
 * @ 2024.08.01     강민호         CSR-2024-0598 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactPremiumMapper")
public interface FtFactPremiumMapper {

	/** 수입보험료팩트 등록 */
	void registFtFactPremium(FtFactPremiumVO vo) throws Exception;

	/** 수입보험료팩트 수정 */
	void modifyFtFactPremium(FtFactPremiumVO vo) throws Exception;

	/** 수입보험료팩트 삭제 */
	void removeFtFactPremium(FtFactPremiumVO vo) throws Exception;

	/** 수입보험료팩트 상세조회 */
	FtFactPremiumVO retrieveFtFactPremium(FtFactPremiumVO vo) throws Exception;

	/** 수입보험료팩트 목록조회 */
	List<?> retrieveFtFactPremiumList(CmmDefaultVO searchVO) throws Exception;

	/** 수입보험료팩트 목록 건수 */
	int retrieveFtFactPremiumListCnt(CmmDefaultVO searchVO);

}
