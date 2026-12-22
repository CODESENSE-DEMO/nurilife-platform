package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.dws.ft.service.FtFactAgentVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactAgentProcMapper.java
 * @Description : 설계사실적팩트 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.15     장혜린         최초생성
 * @ 2018.02.21     권혁진         CSR-2018-0285 성능 개선(인덱스 힌트 추가)
 * @ 2022.03.11     장혜린         CSR-2022-0229 검색조건 기본값 변경
 * @ 2023.02.26     이정민         CSR-2023-0429 개인정보 마스킹 적용
 * @ 2023.08.17     이정민         CSR-2023-0660 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactAgentProcMapper")
public interface FtFactAgentProcMapper {

	/** 처리할 행을 잠그고 조회 */
	FtFactAgentVO selectForUpdate(String factAgentNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<FtFactAgentVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<FtFactAgentVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String factAgentNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String factAgentNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 마감 확정된 행수 */
	int selectClosedCnt(String closeYm) throws Exception;

	/** 재마감횟수 */
	int selectReopenCnt(String closeYm) throws Exception;

	int deleteMonCls(String closeYm) throws Exception;

	int insertMonCls(Map<String, Object> param) throws Exception;

	int updateMonClsReopen(Map<String, Object> param) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String factAgentNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
