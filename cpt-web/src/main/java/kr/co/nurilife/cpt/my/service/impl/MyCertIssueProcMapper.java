package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.cpt.my.service.MyCertIssueVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MyCertIssueProcMapper.java
 * @Description : 증명서발급 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     오지은         최초생성
 * @ 2019.12.11     한승우         CSR-2019-0818 컬럼 추가에 따른 수정
 * @ 2022.10.12     황보람         CSR-2022-0316 페이징 오류 수정
 * @ 2023.10.27     이정민         CSR-2023-0075 성능 개선(인덱스 힌트 추가)
 * @ 2024.10.20     권혁진         CSR-2024-0140 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("myCertIssueProcMapper")
public interface MyCertIssueProcMapper {

	/** 처리할 행을 잠그고 조회 */
	MyCertIssueVO selectForUpdate(String certNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<MyCertIssueVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<MyCertIssueVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String certNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String certNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String certNo) throws Exception;

	/** 삭제되지 않은 첨부 건수 */
	int selectAtchCnt(String certNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;
}
