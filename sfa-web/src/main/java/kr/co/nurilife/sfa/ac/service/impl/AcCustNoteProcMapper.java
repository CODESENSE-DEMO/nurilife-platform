package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.sfa.ac.service.AcCustNoteVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcCustNoteProcMapper.java
 * @Description : 고객메모 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     조은비         최초생성
 * @ 2016.07.03     정수진         CSR-2016-0684 예외처리 보완
 * @ 2021.06.21     최동욱         CSR-2021-0642 금감원 지적사항 반영
 * @ 2021.12.18     임재현         CSR-2021-0121 권한 체크 추가
 * @ 2024.07.12     서준호         CSR-2024-0220 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acCustNoteProcMapper")
public interface AcCustNoteProcMapper {

	/** 처리할 행을 잠그고 조회 */
	AcCustNoteVO selectForUpdate(String noteNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<AcCustNoteVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<AcCustNoteVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String noteNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String noteNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String noteNo) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String noteNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
