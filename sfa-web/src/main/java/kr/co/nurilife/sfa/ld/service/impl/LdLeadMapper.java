package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ld.service.LdLeadVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : LdLeadMapper.java
 * @Description : 가망고객 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     정수진         최초생성
 * @ 2017.10.16     권혁진         CSR-2017-0482 상품 개정 반영
 * @ 2019.08.03     한승우         CSR-2019-0639 정렬순서 변경
 * @ 2020.10.15     정수진         CSR-2020-0357 불필요 로그 정리
 * @ 2022.10.09     박지영         CSR-2022-0323 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ldLeadMapper")
public interface LdLeadMapper {

	/** 가망고객 등록 */
	void registLdLead(LdLeadVO vo) throws Exception;

	/** 가망고객 수정 */
	void modifyLdLead(LdLeadVO vo) throws Exception;

	/** 가망고객 삭제 */
	void removeLdLead(LdLeadVO vo) throws Exception;

	/** 가망고객 상세조회 */
	LdLeadVO retrieveLdLead(LdLeadVO vo) throws Exception;

	/** 가망고객 목록조회 */
	List<?> retrieveLdLeadList(CmmDefaultVO searchVO) throws Exception;

	/** 가망고객 목록 건수 */
	int retrieveLdLeadListCnt(CmmDefaultVO searchVO);

}
