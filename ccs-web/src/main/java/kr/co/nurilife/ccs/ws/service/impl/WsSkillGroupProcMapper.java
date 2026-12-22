package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : WsSkillGroupProcMapper.java
 * @Description : 스킬그룹 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.18     한승우         최초생성
 * @ 2017.08.10     오지은         CSR-2017-0255 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("wsSkillGroupProcMapper")
public interface WsSkillGroupProcMapper {

	/** 처리할 행을 잠그고 조회 */
	WsSkillGroupVO selectForUpdate(String skillNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<WsSkillGroupVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<WsSkillGroupVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String skillNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String skillNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String skillNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
