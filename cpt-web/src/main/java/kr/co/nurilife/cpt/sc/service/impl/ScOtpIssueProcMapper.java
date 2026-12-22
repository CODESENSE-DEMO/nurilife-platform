package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ScOtpIssueProcMapper.java
 * @Description : 인증번호발급 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     김성훈         최초생성
 * @ 2020.05.27     김성훈         CSR-2020-0793 금감원 지적사항 반영
 * @ 2020.05.27     오지은         CSR-2020-0643 권한 체크 추가
 * @ 2021.09.09     서준호         CSR-2021-0256 컬럼 추가에 따른 수정
 * @ 2022.06.20     서준호         CSR-2022-0713 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("scOtpIssueProcMapper")
public interface ScOtpIssueProcMapper {

	/** 처리할 행을 잠그고 조회 */
	ScOtpIssueVO selectForUpdate(String otpNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<ScOtpIssueVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<ScOtpIssueVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String otpNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String otpNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String otpNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String otpNo) throws Exception;
}
