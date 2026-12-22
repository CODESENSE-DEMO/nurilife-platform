package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MbTermsAgreeProcMapper.java
 * @Description : 약관동의 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.28     오지은         최초생성
 * @ 2020.01.23     강민호         CSR-2020-0678 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mbTermsAgreeProcMapper")
public interface MbTermsAgreeProcMapper {

	/** 처리할 행을 잠그고 조회 */
	MbTermsAgreeVO selectForUpdate(String agreeNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<MbTermsAgreeVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<MbTermsAgreeVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String agreeNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String agreeNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String agreeNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String agreeNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
