package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.ct.service.CtConsultVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CtConsultProcMapper.java
 * @Description : 상담이력 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     오지은         최초생성
 * @ 2019.09.01     장혜린         CSR-2019-0621 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ctConsultProcMapper")
public interface CtConsultProcMapper {

	/** 처리할 행을 잠그고 조회 */
	CtConsultVO selectForUpdate(String consultNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<CtConsultVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<CtConsultVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String consultNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String consultNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String consultNo) throws Exception;
}
