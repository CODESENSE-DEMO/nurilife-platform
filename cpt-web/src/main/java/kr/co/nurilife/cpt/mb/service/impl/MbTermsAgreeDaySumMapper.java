package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MbTermsAgreeDaySumMapper.java
 * @Description : 약관동의 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.16     윤태식         최초생성
 * @ 2021.01.15     신미경         CSR-2021-0856 권한 체크 추가
 * @ 2022.12.15     오지은         CSR-2022-0240 페이징 오류 수정
 * @ 2023.02.15     윤태식         CSR-2023-0305 운영 오류 수정
 * @ 2024.08.16     조은비         CSR-2024-0716 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mbTermsAgreeDaySumMapper")
public interface MbTermsAgreeDaySumMapper {

	/** 약관동의 일집계 등록 */
	void registMbTermsAgreeDaySum(MbTermsAgreeDaySumVO vo) throws Exception;

	/** 약관동의 일집계 수정 */
	void modifyMbTermsAgreeDaySum(MbTermsAgreeDaySumVO vo) throws Exception;

	/** 약관동의 일집계 삭제 */
	void removeMbTermsAgreeDaySum(MbTermsAgreeDaySumVO vo) throws Exception;

	/** 약관동의 일집계 상세조회 */
	MbTermsAgreeDaySumVO retrieveMbTermsAgreeDaySum(MbTermsAgreeDaySumVO vo) throws Exception;

	/** 약관동의 일집계 목록조회 */
	List<?> retrieveMbTermsAgreeDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 약관동의 일집계 목록 건수 */
	int retrieveMbTermsAgreeDaySumListCnt(CmmDefaultVO searchVO);

}
