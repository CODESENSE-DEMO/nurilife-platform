package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ed.service.EdCourseDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : EdCourseDtlMapper.java
 * @Description : 교육과정 상세 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     조은비         최초생성
 * @ 2020.03.07     권혁진         CSR-2020-0892 정렬순서 변경
 * @ 2022.02.24     오지은         CSR-2022-0511 금감원 지적사항 반영
 * @ 2022.07.11     정수진         CSR-2022-0239 불필요 로그 정리
 * @ 2023.03.06     박지영         CSR-2023-0056 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("edCourseDtlMapper")
public interface EdCourseDtlMapper {

	/** 교육과정 상세 등록 */
	void registEdCourseDtl(EdCourseDtlVO vo) throws Exception;

	/** 교육과정 상세 수정 */
	void modifyEdCourseDtl(EdCourseDtlVO vo) throws Exception;

	/** 교육과정 상세 삭제 */
	void removeEdCourseDtl(EdCourseDtlVO vo) throws Exception;

	/** 교육과정 상세 상세조회 */
	EdCourseDtlVO retrieveEdCourseDtl(EdCourseDtlVO vo) throws Exception;

	/** 교육과정 상세 목록조회 */
	List<?> retrieveEdCourseDtlList(CmmDefaultVO searchVO) throws Exception;

	/** 교육과정 상세 목록 건수 */
	int retrieveEdCourseDtlListCnt(CmmDefaultVO searchVO);

}
