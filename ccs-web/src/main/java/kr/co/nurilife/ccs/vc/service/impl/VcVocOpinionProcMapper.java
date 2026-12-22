package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : VcVocOpinionProcMapper.java
 * @Description : 고객의소리 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.16     서준호         최초생성
 * @ 2021.10.07     김성훈         CSR-2021-0416 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("vcVocOpinionProcMapper")
public interface VcVocOpinionProcMapper {

	/** 처리할 행을 잠그고 조회 */
	VcVocOpinionVO selectForUpdate(String vocNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<VcVocOpinionVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<VcVocOpinionVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String vocNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String vocNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String vocNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;
}
