package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.sfa.ed.service.EdEnrollVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : EdEnrollProcMapper.java
 * @Description : 수강신청 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.16     한승우         최초생성
 * @ 2018.03.07     정수진         CSR-2018-0325 검색조건 기본값 변경
 * @ 2020.06.23     강민호         CSR-2020-0480 컬럼 추가에 따른 수정
 * @ 2021.06.10     정수진         CSR-2021-0420 상품 개정 반영
 * @ 2021.11.07     장혜린         CSR-2021-0854 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("edEnrollProcMapper")
public interface EdEnrollProcMapper {

	/** 처리할 행을 잠그고 조회 */
	EdEnrollVO selectForUpdate(String enrollNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<EdEnrollVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<EdEnrollVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String enrollNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String enrollNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String enrollNo) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String enrollNo) throws Exception;
}
