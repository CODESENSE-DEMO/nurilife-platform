package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactContractDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactContractDaySumMapper.java
 * @Description : 계약팩트 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     오지은         최초생성
 * @ 2018.04.23     강민호         CSR-2018-0746 금감원 지적사항 반영
 * @ 2019.06.23     서준호         CSR-2019-0681 차세대 전환 대응
 * @ 2023.12.12     정수진         CSR-2023-0609 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactContractDaySumMapper")
public interface FtFactContractDaySumMapper {

	/** 계약팩트 일집계 등록 */
	void registFtFactContractDaySum(FtFactContractDaySumVO vo) throws Exception;

	/** 계약팩트 일집계 수정 */
	void modifyFtFactContractDaySum(FtFactContractDaySumVO vo) throws Exception;

	/** 계약팩트 일집계 삭제 */
	void removeFtFactContractDaySum(FtFactContractDaySumVO vo) throws Exception;

	/** 계약팩트 일집계 상세조회 */
	FtFactContractDaySumVO retrieveFtFactContractDaySum(FtFactContractDaySumVO vo) throws Exception;

	/** 계약팩트 일집계 목록조회 */
	List<?> retrieveFtFactContractDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 계약팩트 일집계 목록 건수 */
	int retrieveFtFactContractDaySumListCnt(CmmDefaultVO searchVO);

}
