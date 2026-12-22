package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.fis.iv.service.IvFundVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : IvFundProcMapper.java
 * @Description : 수익증권 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     서준호         최초생성
 * @ 2023.04.01     임재현         CSR-2023-0899 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ivFundProcMapper")
public interface IvFundProcMapper {

	/** 처리할 행을 잠그고 조회 */
	IvFundVO selectForUpdate(String fundNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<IvFundVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<IvFundVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String fundNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String fundNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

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
