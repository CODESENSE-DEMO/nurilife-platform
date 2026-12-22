package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import kr.co.nurilife.dws.st.service.StSourceFileReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : StSourceFileReconMapper.java
 * @Description : 원천파일 대사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.12     윤태식         최초생성
 * @ 2020.10.13     윤태식         CSR-2020-0824 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("stSourceFileReconMapper")
public interface StSourceFileReconMapper {

	/** 원천파일 대사 등록 */
	void registStSourceFileRecon(StSourceFileReconVO vo) throws Exception;

	/** 원천파일 대사 수정 */
	void modifyStSourceFileRecon(StSourceFileReconVO vo) throws Exception;

	/** 원천파일 대사 삭제 */
	void removeStSourceFileRecon(StSourceFileReconVO vo) throws Exception;

	/** 원천파일 대사 상세조회 */
	StSourceFileReconVO retrieveStSourceFileRecon(StSourceFileReconVO vo) throws Exception;

	/** 원천파일 대사 목록조회 */
	List<?> retrieveStSourceFileReconList(CmmDefaultVO searchVO) throws Exception;

	/** 원천파일 대사 목록 건수 */
	int retrieveStSourceFileReconListCnt(CmmDefaultVO searchVO);

}
