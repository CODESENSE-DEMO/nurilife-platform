package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import kr.co.nurilife.dws.st.service.StChangeLogHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : StChangeLogHistMapper.java
 * @Description : 변경분수집 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.27     신미경         최초생성
 * @ 2018.05.07     김성훈         CSR-2018-0609 성능 개선(인덱스 힌트 추가)
 * @ 2021.11.20     박지영         CSR-2021-0141 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("stChangeLogHistMapper")
public interface StChangeLogHistMapper {

	/** 변경분수집 변경이력 등록 */
	void registStChangeLogHist(StChangeLogHistVO vo) throws Exception;

	/** 변경분수집 변경이력 수정 */
	void modifyStChangeLogHist(StChangeLogHistVO vo) throws Exception;

	/** 변경분수집 변경이력 삭제 */
	void removeStChangeLogHist(StChangeLogHistVO vo) throws Exception;

	/** 변경분수집 변경이력 상세조회 */
	StChangeLogHistVO retrieveStChangeLogHist(StChangeLogHistVO vo) throws Exception;

	/** 변경분수집 변경이력 목록조회 */
	List<?> retrieveStChangeLogHistList(CmmDefaultVO searchVO) throws Exception;

	/** 변경분수집 변경이력 목록 건수 */
	int retrieveStChangeLogHistListCnt(CmmDefaultVO searchVO);

}
