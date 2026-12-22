package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.kp.service.KpPersistencyDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : KpPersistencyDaySumMapper.java
 * @Description : 유지율지표 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.17     조은비         최초생성
 * @ 2018.05.22     최동욱         CSR-2018-0395 화면 항목 변경
 * @ 2020.06.17     정수진         CSR-2020-0190 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("kpPersistencyDaySumMapper")
public interface KpPersistencyDaySumMapper {

	/** 유지율지표 일집계 등록 */
	void registKpPersistencyDaySum(KpPersistencyDaySumVO vo) throws Exception;

	/** 유지율지표 일집계 수정 */
	void modifyKpPersistencyDaySum(KpPersistencyDaySumVO vo) throws Exception;

	/** 유지율지표 일집계 삭제 */
	void removeKpPersistencyDaySum(KpPersistencyDaySumVO vo) throws Exception;

	/** 유지율지표 일집계 상세조회 */
	KpPersistencyDaySumVO retrieveKpPersistencyDaySum(KpPersistencyDaySumVO vo) throws Exception;

	/** 유지율지표 일집계 목록조회 */
	List<?> retrieveKpPersistencyDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 유지율지표 일집계 목록 건수 */
	int retrieveKpPersistencyDaySumListCnt(CmmDefaultVO searchVO);

}
