package kr.co.nurilife.fis.fa.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import kr.co.nurilife.fis.fa.service.FaDisposalVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FaDisposalProcMapper.java
 * @Description : 자산처분 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     김성훈         최초생성
 * @ 2015.07.16     임재현         CSR-2015-0707 운영 오류 수정
 * @ 2021.11.13     정수진         CSR-2021-0436 운영 오류 수정
 * @ 2022.03.06     오지은         CSR-2022-0124 검색조건 기본값 변경
 * @ 2022.10.27     박지영         CSR-2022-0477 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("faDisposalProcMapper")
public interface FaDisposalProcMapper {

	/** 처리할 행을 잠그고 조회 */
	FaDisposalVO selectForUpdate(String disposalNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<FaDisposalVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<FaDisposalVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String disposalNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String disposalNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String disposalNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String disposalNo) throws Exception;

	/** 상세금액 합계 (상세가 없으면 null) */
	BigDecimal selectDetailSum(String disposalNo) throws Exception;

	/** 삭제되지 않은 첨부 건수 */
	int selectAtchCnt(String disposalNo) throws Exception;
}
