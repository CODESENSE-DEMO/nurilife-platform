package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.dws.gv.service.GvMetaColumnVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : GvMetaColumnProcMapper.java
 * @Description : 컬럼메타 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     오지은         최초생성
 * @ 2019.11.28     이정민         CSR-2019-0661 금감원 지적사항 반영
 * @ 2022.10.02     이정민         CSR-2022-0136 개인정보 마스킹 적용
 * @ 2023.12.10     최동욱         CSR-2023-0028 불필요 로그 정리
 * @ 2024.11.16     조은비         CSR-2024-0675 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("gvMetaColumnProcMapper")
public interface GvMetaColumnProcMapper {

	/** 처리할 행을 잠그고 조회 */
	GvMetaColumnVO selectForUpdate(String metaNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<GvMetaColumnVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<GvMetaColumnVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String metaNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String metaNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String metaNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String metaNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String metaNo) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String metaNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
