package kr.co.nurilife.sfa.ld.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : LdLeadProcService.java
 * @Description : 가망고객 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     김성훈         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface LdLeadProcService {

	/**
	 * 배정 처리한다. (등록/보류 → 배정)
	 * @param leadNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void assign(String leadNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 진행시작 처리한다. (배정 → 진행)
	 * @param leadNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void start(String leadNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 보류 처리한다. (배정/진행 → 보류)
	 * @param leadNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void hold(String leadNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 완료 처리한다. (진행 → 완료)
	 * @param leadNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void complete(String leadNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 종결 처리한다. (등록/완료/보류 → 종결)
	 * @param leadNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void close(String leadNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String leadNo) throws Exception;

	/** 처리대상을 뽑는다. 같은 일자에 이미 처리한 건은 다시 뽑지 않는다. */
	int extractTarget(String extrDt, LoginVO user) throws Exception;

	/** 아직 처리하지 않은 대상 */
	List<LdLeadTrgtVO> retrieveOpenTarget(String extrDt) throws Exception;

	/** 대상 처리결과 기록 (01 성공, 02 실패) */
	void recordTarget(LdLeadTrgtVO target, String procResultCd, String reasonCn) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(14일)이 지났는데 끝나지 않은 건 */
	List<LdLeadVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<LdLeadVO> retrieveForExport(String stdDt) throws Exception;
}
