package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.fis.gl.service.GlAccountVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : GlAccountProcMapper.java
 * @Description : 계정과목 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     한승우         최초생성
 * @ 2014.11.13     최동욱         CSR-2014-0855 상품 개정 반영
 * @ 2019.02.14     박지영         CSR-2019-0097 신규 상품 대응
 * @ 2021.04.02     강민호         CSR-2021-0589 운영 오류 수정
 * @ 2023.06.23     신미경         CSR-2023-0599 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("glAccountProcMapper")
public interface GlAccountProcMapper {

	/** 처리할 행을 잠그고 조회 */
	GlAccountVO selectForUpdate(String acctCd) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<GlAccountVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<GlAccountVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String acctCd) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String acctCd) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String acctCd) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String acctCd) throws Exception;

	/** 마감 확정된 행수 */
	int selectClosedCnt(String closeYm) throws Exception;

	/** 재마감횟수 */
	int selectReopenCnt(String closeYm) throws Exception;

	int deleteMonCls(String closeYm) throws Exception;

	int insertMonCls(Map<String, Object> param) throws Exception;

	int updateMonClsReopen(Map<String, Object> param) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String acctCd) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
