package kr.co.nurilife.cpt.my.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : MySimulationProcService.java
 * @Description : 해약환급금조회 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     권혁진         최초생성
 * @ 2022.05.27     신미경         CSR-2022-0867 예외처리 보완
 * @ 2023.06.18     서준호         CSR-2023-0780 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MySimulationProcService {

	/**
	 * 본인확인 처리한다. (신청 → 본인확인)
	 * @param simulNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void verify(String simulNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 접수 처리한다. (본인확인/보완요청 → 접수)
	 * @param simulNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void receive(String simulNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 보완요청 처리한다. (접수 → 보완요청)
	 * @param simulNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void supplement(String simulNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 처리완료 처리한다. (접수 → 처리완료)
	 * @param simulNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void complete(String simulNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 신청취소 처리한다. (신청/본인확인/접수/보완요청 → 신청취소)
	 * @param simulNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void withdraw(String simulNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String simulNo) throws Exception;

	/** 일집계를 다시 만든다. 같은 일자로 여러 번 돌려도 결과가 같다. @return 집계 행수 */
	int summarizeDaily(String stdDt, String jobRunNo) throws Exception;

	/** 처리 오류를 남긴다. (배치/연계에서 호출) */
	void recordError(String simulNo, String errCd, String errCn, LoginVO user) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(10일)이 지났는데 끝나지 않은 건 */
	List<MySimulationVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<MySimulationVO> retrieveForExport(String stdDt) throws Exception;
}
