package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactAgentDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactAgentDaySumMapper.java
 * @Description : 설계사실적팩트 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     정수진         최초생성
 * @ 2019.05.18     정수진         CSR-2019-0867 개인정보 마스킹 적용
 * @ 2020.04.02     조은비         CSR-2020-0811 페이징 오류 수정
 * @ 2021.08.06     박지영         CSR-2021-0421 성능 개선(인덱스 힌트 추가)
 * @ 2024.03.11     박지영         CSR-2024-0482 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactAgentDaySumMapper")
public interface FtFactAgentDaySumMapper {

	/** 설계사실적팩트 일집계 등록 */
	void registFtFactAgentDaySum(FtFactAgentDaySumVO vo) throws Exception;

	/** 설계사실적팩트 일집계 수정 */
	void modifyFtFactAgentDaySum(FtFactAgentDaySumVO vo) throws Exception;

	/** 설계사실적팩트 일집계 삭제 */
	void removeFtFactAgentDaySum(FtFactAgentDaySumVO vo) throws Exception;

	/** 설계사실적팩트 일집계 상세조회 */
	FtFactAgentDaySumVO retrieveFtFactAgentDaySum(FtFactAgentDaySumVO vo) throws Exception;

	/** 설계사실적팩트 일집계 목록조회 */
	List<?> retrieveFtFactAgentDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 설계사실적팩트 일집계 목록 건수 */
	int retrieveFtFactAgentDaySumListCnt(CmmDefaultVO searchVO);

}
