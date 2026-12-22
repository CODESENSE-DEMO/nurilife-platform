package kr.co.nurilife.ccs.ws.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : WsSkillGroupProcService.java
 * @Description : 스킬그룹 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     김성훈         최초생성
 * @ 2018.07.18     조은비         CSR-2018-0192 신규 상품 대응
 * @ 2021.07.25     장혜린         CSR-2021-0156 권한 체크 추가
 * @ 2023.09.04     조은비         CSR-2023-0083 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface WsSkillGroupProcService {

	/**
	 * 상담원배정 처리한다. (접수/이관 → 배정)
	 * @param skillNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void allocate(String skillNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 처리시작 처리한다. (배정 → 처리중)
	 * @param skillNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void begin(String skillNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 이관 처리한다. (배정/처리중 → 이관)
	 * @param skillNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void transfer(String skillNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 처리완료 처리한다. (처리중 → 처리완료)
	 * @param skillNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void finish(String skillNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 종결 처리한다. (처리완료 → 종결)
	 * @param skillNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void terminate(String skillNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String skillNo) throws Exception;

	/** 일집계를 다시 만든다. 같은 일자로 여러 번 돌려도 결과가 같다. @return 집계 행수 */
	int summarizeDaily(String stdDt, String jobRunNo) throws Exception;

	/** 스킬명을(를) 정정하고 정정 내역을 남긴다. */
	void correct(String skillNo, String aftValue, String reasonCn, LoginVO user) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(7일)이 지났는데 끝나지 않은 건 */
	List<WsSkillGroupVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<WsSkillGroupVO> retrieveForExport(String stdDt) throws Exception;
}
