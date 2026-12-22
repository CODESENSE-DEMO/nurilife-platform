package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.mb.service.MbMemberCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MbMemberCrctMapper.java
 * @Description : 포털회원 정정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     황보람         최초생성
 * @ 2019.04.24     임재현         CSR-2019-0053 예외처리 보완
 * @ 2020.03.02     한승우         CSR-2020-0708 검색조건 기본값 변경
 * @ 2021.01.17     장혜린         CSR-2021-0182 페이징 오류 수정
 * @ 2023.10.22     최동욱         CSR-2023-0434 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mbMemberCrctMapper")
public interface MbMemberCrctMapper {

	/** 포털회원 정정 등록 */
	void registMbMemberCrct(MbMemberCrctVO vo) throws Exception;

	/** 포털회원 정정 수정 */
	void modifyMbMemberCrct(MbMemberCrctVO vo) throws Exception;

	/** 포털회원 정정 삭제 */
	void removeMbMemberCrct(MbMemberCrctVO vo) throws Exception;

	/** 포털회원 정정 상세조회 */
	MbMemberCrctVO retrieveMbMemberCrct(MbMemberCrctVO vo) throws Exception;

	/** 포털회원 정정 목록조회 */
	List<?> retrieveMbMemberCrctList(CmmDefaultVO searchVO) throws Exception;

	/** 포털회원 정정 목록 건수 */
	int retrieveMbMemberCrctListCnt(CmmDefaultVO searchVO);

}
