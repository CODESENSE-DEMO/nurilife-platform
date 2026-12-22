package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.cpt.mb.service.MbMemberVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MbMemberProcMapper.java
 * @Description : 포털회원 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.17     오지은         최초생성
 * @ 2024.04.08     박지영         CSR-2024-0788 성능 개선(인덱스 힌트 추가)
 * @ 2024.06.09     황보람         CSR-2024-0188 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mbMemberProcMapper")
public interface MbMemberProcMapper {

	/** 처리할 행을 잠그고 조회 */
	MbMemberVO selectForUpdate(String memberNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<MbMemberVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<MbMemberVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String memberNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String memberNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String memberNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String memberNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
