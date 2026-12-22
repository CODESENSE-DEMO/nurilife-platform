package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.fis.rs.service.RsReserveVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RsReserveProcMapper.java
 * @Description : 책임준비금 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     김성훈         최초생성
 * @ 2018.08.13     서준호         CSR-2018-0171 권한 체크 추가
 * @ 2023.06.21     황보람         CSR-2023-0803 금감원 지적사항 반영
 * @ 2023.12.18     최동욱         CSR-2023-0721 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rsReserveProcMapper")
public interface RsReserveProcMapper {

	/** 처리할 행을 잠그고 조회 */
	RsReserveVO selectForUpdate(String reserveNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<RsReserveVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<RsReserveVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String reserveNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String reserveNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String reserveNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String reserveNo) throws Exception;

	/** 마감 확정된 행수 */
	int selectClosedCnt(String closeYm) throws Exception;

	/** 재마감횟수 */
	int selectReopenCnt(String closeYm) throws Exception;

	int deleteMonCls(String closeYm) throws Exception;

	int insertMonCls(Map<String, Object> param) throws Exception;

	int updateMonClsReopen(Map<String, Object> param) throws Exception;

	/** 일자별 건수(CNT)/금액(AMT) */
	Map<String, Object> selectDayTotal(String stdDt) throws Exception;

	int selectNextReconSeq(String stdDt) throws Exception;
}
