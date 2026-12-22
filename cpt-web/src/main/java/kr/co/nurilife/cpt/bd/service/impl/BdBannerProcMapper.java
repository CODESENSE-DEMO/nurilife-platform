package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.cpt.bd.service.BdBannerVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BdBannerProcMapper.java
 * @Description : 배너 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.28     최동욱         최초생성
 * @ 2019.06.26     한승우         CSR-2019-0084 개인정보 마스킹 적용
 * @ 2021.05.19     이정민         CSR-2021-0498 개인정보 마스킹 적용
 * @ 2022.07.27     윤태식         CSR-2022-0859 페이징 오류 수정
 * @ 2023.05.25     장혜린         CSR-2023-0487 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("bdBannerProcMapper")
public interface BdBannerProcMapper {

	/** 처리할 행을 잠그고 조회 */
	BdBannerVO selectForUpdate(String bannerNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<BdBannerVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<BdBannerVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String bannerNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String bannerNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String bannerNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String bannerNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String bannerNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;
}
