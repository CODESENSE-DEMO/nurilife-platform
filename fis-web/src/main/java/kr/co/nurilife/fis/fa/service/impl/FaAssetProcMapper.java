package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.fis.fa.service.FaAssetVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FaAssetProcMapper.java
 * @Description : 고정자산 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.02     임재현         최초생성
 * @ 2017.03.10     권혁진         CSR-2017-0313 운영 오류 수정
 * @ 2021.12.24     한승우         CSR-2021-0752 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("faAssetProcMapper")
public interface FaAssetProcMapper {

	/** 처리할 행을 잠그고 조회 */
	FaAssetVO selectForUpdate(String assetNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<FaAssetVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<FaAssetVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String assetNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String assetNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String assetNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String assetNo) throws Exception;

	/** 마감 확정된 행수 */
	int selectClosedCnt(String closeYm) throws Exception;

	/** 재마감횟수 */
	int selectReopenCnt(String closeYm) throws Exception;

	int deleteMonCls(String closeYm) throws Exception;

	int insertMonCls(Map<String, Object> param) throws Exception;

	int updateMonClsReopen(Map<String, Object> param) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String assetNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
