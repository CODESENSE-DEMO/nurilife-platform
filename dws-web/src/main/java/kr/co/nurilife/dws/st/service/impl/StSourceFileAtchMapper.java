package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import kr.co.nurilife.dws.st.service.StSourceFileAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : StSourceFileAtchMapper.java
 * @Description : 원천파일 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     권혁진         최초생성
 * @ 2018.04.21     한승우         CSR-2018-0884 조회조건 추가
 * @ 2021.03.14     황보람         CSR-2021-0269 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("stSourceFileAtchMapper")
public interface StSourceFileAtchMapper {

	/** 원천파일 첨부 등록 */
	void registStSourceFileAtch(StSourceFileAtchVO vo) throws Exception;

	/** 원천파일 첨부 수정 */
	void modifyStSourceFileAtch(StSourceFileAtchVO vo) throws Exception;

	/** 원천파일 첨부 삭제 */
	void removeStSourceFileAtch(StSourceFileAtchVO vo) throws Exception;

	/** 원천파일 첨부 상세조회 */
	StSourceFileAtchVO retrieveStSourceFileAtch(StSourceFileAtchVO vo) throws Exception;

	/** 원천파일 첨부 목록조회 */
	List<?> retrieveStSourceFileAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 원천파일 첨부 목록 건수 */
	int retrieveStSourceFileAtchListCnt(CmmDefaultVO searchVO);

}
