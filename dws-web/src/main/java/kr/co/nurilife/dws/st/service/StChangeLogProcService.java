package kr.co.nurilife.dws.st.service;

import java.math.BigDecimal;
import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : StChangeLogProcService.java
 * @Description : 변경분수집 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     신미경         최초생성
 * @ 2023.06.05     한승우         CSR-2023-0487 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface StChangeLogProcService {

	/**
	 * 추출 처리한다. (대기/오류 → 추출)
	 * @param changeLogNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void extract(String changeLogNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 정제 처리한다. (추출 → 정제)
	 * @param changeLogNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void cleanse(String changeLogNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 적재 처리한다. (정제 → 적재)
	 * @param changeLogNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void load(String changeLogNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 검증 처리한다. (적재 → 검증완료)
	 * @param changeLogNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void verify(String changeLogNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 오류처리 처리한다. (대기/추출/정제/적재 → 오류)
	 * @param changeLogNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void fail(String changeLogNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String changeLogNo) throws Exception;

	/**
	 * 원천시스템이 알려준 건수/금액과 우리 쪽 집계를 비교해 남긴다.
	 * @return 차이가 없으면 true
	 */
	boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception;

	/** 처리대상을 뽑는다. 같은 일자에 이미 처리한 건은 다시 뽑지 않는다. */
	int extractTarget(String extrDt, LoginVO user) throws Exception;

	/** 아직 처리하지 않은 대상 */
	List<StChangeLogTrgtVO> retrieveOpenTarget(String extrDt) throws Exception;

	/** 대상 처리결과 기록 (01 성공, 02 실패) */
	void recordTarget(StChangeLogTrgtVO target, String procResultCd, String reasonCn) throws Exception;

	/** 처리 오류를 남긴다. (배치/연계에서 호출) */
	void recordError(String changeLogNo, String errCd, String errCn, LoginVO user) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(2일)이 지났는데 끝나지 않은 건 */
	List<StChangeLogVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<StChangeLogVO> retrieveForExport(String stdDt) throws Exception;
}
