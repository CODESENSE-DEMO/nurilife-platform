package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import kr.co.nurilife.dws.st.service.StSourceFileHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : StSourceFileHistMapper.java
 * @Description : 원천파일 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     황보람         최초생성
 * @ 2018.05.02     장혜린         CSR-2018-0349 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("stSourceFileHistMapper")
public interface StSourceFileHistMapper {

	/** 원천파일 변경이력 등록 */
	void registStSourceFileHist(StSourceFileHistVO vo) throws Exception;

	/** 원천파일 변경이력 수정 */
	void modifyStSourceFileHist(StSourceFileHistVO vo) throws Exception;

	/** 원천파일 변경이력 삭제 */
	void removeStSourceFileHist(StSourceFileHistVO vo) throws Exception;

	/** 원천파일 변경이력 상세조회 */
	StSourceFileHistVO retrieveStSourceFileHist(StSourceFileHistVO vo) throws Exception;

	/** 원천파일 변경이력 목록조회 */
	List<?> retrieveStSourceFileHistList(CmmDefaultVO searchVO) throws Exception;

	/** 원천파일 변경이력 목록 건수 */
	int retrieveStSourceFileHistListCnt(CmmDefaultVO searchVO);

}
