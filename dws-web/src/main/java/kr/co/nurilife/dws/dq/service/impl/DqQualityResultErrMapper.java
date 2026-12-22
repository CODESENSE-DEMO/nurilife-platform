package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dq.service.DqQualityResultErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DqQualityResultErrMapper.java
 * @Description : 품질점검결과 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     오지은         최초생성
 * @ 2020.10.21     장혜린         CSR-2020-0890 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dqQualityResultErrMapper")
public interface DqQualityResultErrMapper {

	/** 품질점검결과 오류 등록 */
	void registDqQualityResultErr(DqQualityResultErrVO vo) throws Exception;

	/** 품질점검결과 오류 수정 */
	void modifyDqQualityResultErr(DqQualityResultErrVO vo) throws Exception;

	/** 품질점검결과 오류 삭제 */
	void removeDqQualityResultErr(DqQualityResultErrVO vo) throws Exception;

	/** 품질점검결과 오류 상세조회 */
	DqQualityResultErrVO retrieveDqQualityResultErr(DqQualityResultErrVO vo) throws Exception;

	/** 품질점검결과 오류 목록조회 */
	List<?> retrieveDqQualityResultErrList(CmmDefaultVO searchVO) throws Exception;

	/** 품질점검결과 오류 목록 건수 */
	int retrieveDqQualityResultErrListCnt(CmmDefaultVO searchVO);

}
