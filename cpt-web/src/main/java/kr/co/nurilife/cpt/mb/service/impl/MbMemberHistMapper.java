package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.mb.service.MbMemberHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MbMemberHistMapper.java
 * @Description : 포털회원 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     한승우         최초생성
 * @ 2020.09.13     윤태식         CSR-2020-0624 검색조건 기본값 변경
 * @ 2023.03.11     윤태식         CSR-2023-0534 컬럼 추가에 따른 수정
 * @ 2023.09.26     서준호         CSR-2023-0816 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mbMemberHistMapper")
public interface MbMemberHistMapper {

	/** 포털회원 변경이력 등록 */
	void registMbMemberHist(MbMemberHistVO vo) throws Exception;

	/** 포털회원 변경이력 수정 */
	void modifyMbMemberHist(MbMemberHistVO vo) throws Exception;

	/** 포털회원 변경이력 삭제 */
	void removeMbMemberHist(MbMemberHistVO vo) throws Exception;

	/** 포털회원 변경이력 상세조회 */
	MbMemberHistVO retrieveMbMemberHist(MbMemberHistVO vo) throws Exception;

	/** 포털회원 변경이력 목록조회 */
	List<?> retrieveMbMemberHistList(CmmDefaultVO searchVO) throws Exception;

	/** 포털회원 변경이력 목록 건수 */
	int retrieveMbMemberHistListCnt(CmmDefaultVO searchVO);

}
