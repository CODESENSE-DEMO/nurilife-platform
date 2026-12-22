package kr.co.nurilife.dws.dq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : DqQualityResultProcService.java
 * @Description : 품질점검결과 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.17     한승우         최초생성
 * @ 2022.04.10     한승우         CSR-2022-0352 정렬순서 변경
 * @ 2022.10.23     신미경         CSR-2022-0163 정렬순서 변경
 * @ 2023.03.14     임재현         CSR-2023-0488 예외처리 보완
 * @ 2024.06.14     황보람         CSR-2024-0341 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DqQualityResultProcService {

	/**
	 * 추출 처리한다. (대기/오류 → 추출)
	 * @param dqResultNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void extract(String dqResultNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 정제 처리한다. (추출 → 정제)
	 * @param dqResultNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void cleanse(String dqResultNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 적재 처리한다. (정제 → 적재)
	 * @param dqResultNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void load(String dqResultNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 검증 처리한다. (적재 → 검증완료)
	 * @param dqResultNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void verify(String dqResultNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 오류처리 처리한다. (대기/추출/정제/적재 → 오류)
	 * @param dqResultNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void fail(String dqResultNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String dqResultNo) throws Exception;

	/** 처리 오류를 남긴다. (배치/연계에서 호출) */
	void recordError(String dqResultNo, String errCd, String errCn, LoginVO user) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(2일)이 지났는데 끝나지 않은 건 */
	List<DqQualityResultVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<DqQualityResultVO> retrieveForExport(String stdDt) throws Exception;
}
