package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import kr.co.nurilife.dws.st.service.StChangeLogErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : StChangeLogErrMapper.java
 * @Description : 변경분수집 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     윤태식         최초생성
 * @ 2019.05.12     조은비         CSR-2019-0572 개인정보 마스킹 적용
 * @ 2021.12.15     조은비         CSR-2021-0392 금감원 지적사항 반영
 * @ 2022.01.05     박지영         CSR-2022-0260 차세대 전환 대응
 * @ 2024.08.04     한승우         CSR-2024-0819 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("stChangeLogErrMapper")
public interface StChangeLogErrMapper {

	/** 변경분수집 오류 등록 */
	void registStChangeLogErr(StChangeLogErrVO vo) throws Exception;

	/** 변경분수집 오류 수정 */
	void modifyStChangeLogErr(StChangeLogErrVO vo) throws Exception;

	/** 변경분수집 오류 삭제 */
	void removeStChangeLogErr(StChangeLogErrVO vo) throws Exception;

	/** 변경분수집 오류 상세조회 */
	StChangeLogErrVO retrieveStChangeLogErr(StChangeLogErrVO vo) throws Exception;

	/** 변경분수집 오류 목록조회 */
	List<?> retrieveStChangeLogErrList(CmmDefaultVO searchVO) throws Exception;

	/** 변경분수집 오류 목록 건수 */
	int retrieveStChangeLogErrListCnt(CmmDefaultVO searchVO);

}
