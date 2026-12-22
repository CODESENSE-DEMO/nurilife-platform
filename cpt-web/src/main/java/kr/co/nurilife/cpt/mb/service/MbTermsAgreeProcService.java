package kr.co.nurilife.cpt.mb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : MbTermsAgreeProcService.java
 * @Description : 약관동의 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     김성훈         최초생성
 * @ 2020.11.11     장혜린         CSR-2020-0885 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MbTermsAgreeProcService {

	/**
	 * 본인확인 처리한다. (신청 → 본인확인)
	 * @param agreeNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void verify(String agreeNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 접수 처리한다. (본인확인/보완요청 → 접수)
	 * @param agreeNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void receive(String agreeNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 보완요청 처리한다. (접수 → 보완요청)
	 * @param agreeNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void supplement(String agreeNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 처리완료 처리한다. (접수 → 처리완료)
	 * @param agreeNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void complete(String agreeNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 신청취소 처리한다. (신청/본인확인/접수/보완요청 → 신청취소)
	 * @param agreeNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void withdraw(String agreeNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String agreeNo) throws Exception;

	/** 일집계를 다시 만든다. 같은 일자로 여러 번 돌려도 결과가 같다. @return 집계 행수 */
	int summarizeDaily(String stdDt, String jobRunNo) throws Exception;

	/** 회원명을(를) 정정하고 정정 내역을 남긴다. */
	void correct(String agreeNo, String aftValue, String reasonCn, LoginVO user) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(10일)이 지났는데 끝나지 않은 건 */
	List<MbTermsAgreeVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<MbTermsAgreeVO> retrieveForExport(String stdDt) throws Exception;
}
