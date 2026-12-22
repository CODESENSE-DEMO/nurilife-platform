package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactPremiumHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactPremiumHistMapper.java
 * @Description : 수입보험료팩트 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.03     한승우         최초생성
 * @ 2023.08.19     박지영         CSR-2023-0013 운영 오류 수정
 * @ 2023.09.02     윤태식         CSR-2023-0687 차세대 전환 대응
 * @ 2024.05.24     황보람         CSR-2024-0550 권한 체크 추가
 * @ 2024.07.21     황보람         CSR-2024-0476 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactPremiumHistMapper")
public interface FtFactPremiumHistMapper {

	/** 수입보험료팩트 변경이력 등록 */
	void registFtFactPremiumHist(FtFactPremiumHistVO vo) throws Exception;

	/** 수입보험료팩트 변경이력 수정 */
	void modifyFtFactPremiumHist(FtFactPremiumHistVO vo) throws Exception;

	/** 수입보험료팩트 변경이력 삭제 */
	void removeFtFactPremiumHist(FtFactPremiumHistVO vo) throws Exception;

	/** 수입보험료팩트 변경이력 상세조회 */
	FtFactPremiumHistVO retrieveFtFactPremiumHist(FtFactPremiumHistVO vo) throws Exception;

	/** 수입보험료팩트 변경이력 목록조회 */
	List<?> retrieveFtFactPremiumHistList(CmmDefaultVO searchVO) throws Exception;

	/** 수입보험료팩트 변경이력 목록 건수 */
	int retrieveFtFactPremiumHistListCnt(CmmDefaultVO searchVO);

}
