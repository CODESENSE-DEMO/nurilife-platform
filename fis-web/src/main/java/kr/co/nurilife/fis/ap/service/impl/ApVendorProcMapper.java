package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.fis.ap.service.ApVendorVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ApVendorProcMapper.java
 * @Description : 거래처 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.08     서준호         최초생성
 * @ 2013.11.01     황보람         CSR-2013-0788 검색조건 기본값 변경
 * @ 2018.01.21     정수진         CSR-2018-0687 신규 상품 대응
 * @ 2020.11.28     최동욱         CSR-2020-0483 컬럼 추가에 따른 수정
 * @ 2023.05.04     서준호         CSR-2023-0615 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("apVendorProcMapper")
public interface ApVendorProcMapper {

	/** 처리할 행을 잠그고 조회 */
	ApVendorVO selectForUpdate(String vendorCd) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<ApVendorVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<ApVendorVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String vendorCd) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String vendorCd) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String vendorCd) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String vendorCd) throws Exception;

	/** 삭제되지 않은 첨부 건수 */
	int selectAtchCnt(String vendorCd) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String vendorCd) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
