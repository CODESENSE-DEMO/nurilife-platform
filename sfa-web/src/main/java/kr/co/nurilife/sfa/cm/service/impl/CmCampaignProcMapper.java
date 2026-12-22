package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.sfa.cm.service.CmCampaignTrgtVO;
import kr.co.nurilife.sfa.cm.service.CmCampaignVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CmCampaignProcMapper.java
 * @Description : 캠페인 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.16     장혜린         최초생성
 * @ 2017.10.03     서준호         CSR-2017-0671 신규 상품 대응
 * @ 2021.02.23     최동욱         CSR-2021-0607 예외처리 보완
 * @ 2021.05.03     조은비         CSR-2021-0044 조회조건 추가
 * @ 2022.07.10     신미경         CSR-2022-0728 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cmCampaignProcMapper")
public interface CmCampaignProcMapper {

	/** 처리할 행을 잠그고 조회 */
	CmCampaignVO selectForUpdate(String campNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<CmCampaignVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<CmCampaignVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String campNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String campNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String campNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String campNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String campNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	int deleteOpenTrgt(String extrDt) throws Exception;

	int insertTrgt(Map<String, Object> param) throws Exception;

	List<CmCampaignTrgtVO> selectOpenTrgt(String extrDt) throws Exception;

	int updateTrgtResult(Map<String, Object> param) throws Exception;
}
