package kr.co.nurilife.dws.gv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : GvAccessGrantProcService.java
 * @Description : 데이터권한 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     최동욱         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GvAccessGrantProcService {

	/**
	 * 추출 처리한다. (대기/오류 → 추출)
	 * @param grantNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void extract(String grantNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 정제 처리한다. (추출 → 정제)
	 * @param grantNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void cleanse(String grantNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 적재 처리한다. (정제 → 적재)
	 * @param grantNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void load(String grantNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 검증 처리한다. (적재 → 검증완료)
	 * @param grantNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void verify(String grantNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 오류처리 처리한다. (대기/추출/정제/적재 → 오류)
	 * @param grantNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void fail(String grantNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String grantNo) throws Exception;

	/** 결재를 올린다. 결재가 끝나기 전에는 마지막 단계로 넘어갈 수 없다. */
	void requestApproval(String grantNo, LoginVO user, String opinionCn) throws Exception;

	/** 결재한다. 올린 사람은 결재할 수 없다. */
	void decideApproval(String grantNo, boolean approved, LoginVO user, String opinionCn) throws Exception;

	/** 처리대상을 뽑는다. 같은 일자에 이미 처리한 건은 다시 뽑지 않는다. */
	int extractTarget(String extrDt, LoginVO user) throws Exception;

	/** 아직 처리하지 않은 대상 */
	List<GvAccessGrantTrgtVO> retrieveOpenTarget(String extrDt) throws Exception;

	/** 대상 처리결과 기록 (01 성공, 02 실패) */
	void recordTarget(GvAccessGrantTrgtVO target, String procResultCd, String reasonCn) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(2일)이 지났는데 끝나지 않은 건 */
	List<GvAccessGrantVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<GvAccessGrantVO> retrieveForExport(String stdDt) throws Exception;
}
