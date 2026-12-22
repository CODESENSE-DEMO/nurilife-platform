package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactPremiumReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactPremiumReconMapper.java
 * @Description : 수입보험료팩트 대사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     황보람         최초생성
 * @ 2019.05.23     임재현         CSR-2019-0267 검색조건 기본값 변경
 * @ 2020.05.20     한승우         CSR-2020-0735 성능 개선(인덱스 힌트 추가)
 * @ 2020.08.10     김성훈         CSR-2020-0190 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactPremiumReconMapper")
public interface FtFactPremiumReconMapper {

	/** 수입보험료팩트 대사 등록 */
	void registFtFactPremiumRecon(FtFactPremiumReconVO vo) throws Exception;

	/** 수입보험료팩트 대사 수정 */
	void modifyFtFactPremiumRecon(FtFactPremiumReconVO vo) throws Exception;

	/** 수입보험료팩트 대사 삭제 */
	void removeFtFactPremiumRecon(FtFactPremiumReconVO vo) throws Exception;

	/** 수입보험료팩트 대사 상세조회 */
	FtFactPremiumReconVO retrieveFtFactPremiumRecon(FtFactPremiumReconVO vo) throws Exception;

	/** 수입보험료팩트 대사 목록조회 */
	List<?> retrieveFtFactPremiumReconList(CmmDefaultVO searchVO) throws Exception;

	/** 수입보험료팩트 대사 목록 건수 */
	int retrieveFtFactPremiumReconListCnt(CmmDefaultVO searchVO);

}
