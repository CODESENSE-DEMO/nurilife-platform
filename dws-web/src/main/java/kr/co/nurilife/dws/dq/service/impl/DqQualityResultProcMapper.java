package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.dws.dq.service.DqQualityResultVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DqQualityResultProcMapper.java
 * @Description : 품질점검결과 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     윤태식         최초생성
 * @ 2018.05.16     한승우         CSR-2018-0335 성능 개선(인덱스 힌트 추가)
 * @ 2019.10.22     김성훈         CSR-2019-0704 신규 상품 대응
 * @ 2023.02.15     박지영         CSR-2023-0154 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dqQualityResultProcMapper")
public interface DqQualityResultProcMapper {

	/** 처리할 행을 잠그고 조회 */
	DqQualityResultVO selectForUpdate(String dqResultNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<DqQualityResultVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<DqQualityResultVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String dqResultNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String dqResultNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String dqResultNo) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String dqResultNo) throws Exception;
}
