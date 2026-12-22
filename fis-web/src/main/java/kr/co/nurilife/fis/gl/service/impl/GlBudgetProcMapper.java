package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.fis.gl.service.GlBudgetVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : GlBudgetProcMapper.java
 * @Description : 예산 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.11     장혜린         최초생성
 * @ 2016.04.17     김성훈         CSR-2016-0432 운영 오류 수정
 * @ 2018.09.01     김성훈         CSR-2018-0693 페이징 오류 수정
 * @ 2018.12.27     조은비         CSR-2018-0613 페이징 오류 수정
 * @ 2021.10.19     김성훈         CSR-2021-0511 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("glBudgetProcMapper")
public interface GlBudgetProcMapper {

	/** 처리할 행을 잠그고 조회 */
	GlBudgetVO selectForUpdate(String budgetNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<GlBudgetVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<GlBudgetVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String budgetNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String budgetNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String budgetNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String budgetNo) throws Exception;

	/** 마감 확정된 행수 */
	int selectClosedCnt(String closeYm) throws Exception;

	/** 재마감횟수 */
	int selectReopenCnt(String closeYm) throws Exception;

	int deleteMonCls(String closeYm) throws Exception;

	int insertMonCls(Map<String, Object> param) throws Exception;

	int updateMonClsReopen(Map<String, Object> param) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String budgetNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
