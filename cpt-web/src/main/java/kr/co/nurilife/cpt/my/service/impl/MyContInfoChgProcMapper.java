package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.cpt.my.service.MyContInfoChgVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MyContInfoChgProcMapper.java
 * @Description : 계약정보변경 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.21     정수진         최초생성
 * @ 2019.04.19     최동욱         CSR-2019-0787 조회조건 추가
 * @ 2021.04.06     박지영         CSR-2021-0860 예외처리 보완
 * @ 2023.06.19     한승우         CSR-2023-0279 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("myContInfoChgProcMapper")
public interface MyContInfoChgProcMapper {

	/** 처리할 행을 잠그고 조회 */
	MyContInfoChgVO selectForUpdate(String chgReqNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<MyContInfoChgVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<MyContInfoChgVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String chgReqNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String chgReqNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String chgReqNo) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String chgReqNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
