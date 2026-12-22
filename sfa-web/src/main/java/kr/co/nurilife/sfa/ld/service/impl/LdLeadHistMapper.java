package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ld.service.LdLeadHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : LdLeadHistMapper.java
 * @Description : 가망고객 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     윤태식         최초생성
 * @ 2017.08.02     임재현         CSR-2017-0101 예외처리 보완
 * @ 2021.05.08     장혜린         CSR-2021-0553 차세대 전환 대응
 * @ 2022.10.11     권혁진         CSR-2022-0812 신규 상품 대응
 * @ 2023.09.27     조은비         CSR-2023-0112 페이징 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ldLeadHistMapper")
public interface LdLeadHistMapper {

	/** 가망고객 변경이력 등록 */
	void registLdLeadHist(LdLeadHistVO vo) throws Exception;

	/** 가망고객 변경이력 수정 */
	void modifyLdLeadHist(LdLeadHistVO vo) throws Exception;

	/** 가망고객 변경이력 삭제 */
	void removeLdLeadHist(LdLeadHistVO vo) throws Exception;

	/** 가망고객 변경이력 상세조회 */
	LdLeadHistVO retrieveLdLeadHist(LdLeadHistVO vo) throws Exception;

	/** 가망고객 변경이력 목록조회 */
	List<?> retrieveLdLeadHistList(CmmDefaultVO searchVO) throws Exception;

	/** 가망고객 변경이력 목록 건수 */
	int retrieveLdLeadHistListCnt(CmmDefaultVO searchVO);

}
