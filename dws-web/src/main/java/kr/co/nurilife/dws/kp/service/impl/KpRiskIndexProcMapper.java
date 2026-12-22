package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.dws.kp.service.KpRiskIndexVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : KpRiskIndexProcMapper.java
 * @Description : 리스크지표 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     윤태식         최초생성
 * @ 2019.09.06     장혜린         CSR-2019-0895 조회조건 추가
 * @ 2020.01.14     강민호         CSR-2020-0056 컬럼 추가에 따른 수정
 * @ 2024.11.19     조은비         CSR-2024-0147 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("kpRiskIndexProcMapper")
public interface KpRiskIndexProcMapper {

	/** 처리할 행을 잠그고 조회 */
	KpRiskIndexVO selectForUpdate(String riskNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<KpRiskIndexVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<KpRiskIndexVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String riskNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String riskNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String riskNo) throws Exception;

	/** 마감 확정된 행수 */
	int selectClosedCnt(String closeYm) throws Exception;

	/** 재마감횟수 */
	int selectReopenCnt(String closeYm) throws Exception;

	int deleteMonCls(String closeYm) throws Exception;

	int insertMonCls(Map<String, Object> param) throws Exception;

	int updateMonClsReopen(Map<String, Object> param) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String riskNo) throws Exception;
}
