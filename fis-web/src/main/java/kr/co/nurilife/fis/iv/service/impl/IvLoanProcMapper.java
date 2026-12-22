package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.fis.iv.service.IvLoanVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : IvLoanProcMapper.java
 * @Description : 대출자산 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.24     신미경         최초생성
 * @ 2020.06.12     황보람         CSR-2020-0477 컬럼 추가에 따른 수정
 * @ 2021.04.14     임재현         CSR-2021-0301 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ivLoanProcMapper")
public interface IvLoanProcMapper {

	/** 처리할 행을 잠그고 조회 */
	IvLoanVO selectForUpdate(String loanNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<IvLoanVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<IvLoanVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String loanNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String loanNo) throws Exception;

	/** 마감 확정된 행수 */
	int selectClosedCnt(String closeYm) throws Exception;

	/** 재마감횟수 */
	int selectReopenCnt(String closeYm) throws Exception;

	int deleteMonCls(String closeYm) throws Exception;

	int insertMonCls(Map<String, Object> param) throws Exception;

	int updateMonClsReopen(Map<String, Object> param) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String loanNo) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String loanNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
