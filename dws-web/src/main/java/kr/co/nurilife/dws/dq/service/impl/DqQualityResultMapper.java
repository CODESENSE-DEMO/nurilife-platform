package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dq.service.DqQualityResultVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DqQualityResultMapper.java
 * @Description : 품질점검결과 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     서준호         최초생성
 * @ 2022.11.17     이정민         CSR-2022-0613 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dqQualityResultMapper")
public interface DqQualityResultMapper {

	/** 품질점검결과 등록 */
	void registDqQualityResult(DqQualityResultVO vo) throws Exception;

	/** 품질점검결과 수정 */
	void modifyDqQualityResult(DqQualityResultVO vo) throws Exception;

	/** 품질점검결과 삭제 */
	void removeDqQualityResult(DqQualityResultVO vo) throws Exception;

	/** 품질점검결과 상세조회 */
	DqQualityResultVO retrieveDqQualityResult(DqQualityResultVO vo) throws Exception;

	/** 품질점검결과 목록조회 */
	List<?> retrieveDqQualityResultList(CmmDefaultVO searchVO) throws Exception;

	/** 품질점검결과 목록 건수 */
	int retrieveDqQualityResultListCnt(CmmDefaultVO searchVO);

}
