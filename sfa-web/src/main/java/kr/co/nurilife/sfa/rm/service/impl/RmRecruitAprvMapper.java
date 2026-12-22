package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.rm.service.RmRecruitAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RmRecruitAprvMapper.java
 * @Description : 위촉 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.10     신미경         최초생성
 * @ 2017.10.20     강민호         CSR-2017-0600 신규 상품 대응
 * @ 2017.12.24     신미경         CSR-2017-0529 불필요 로그 정리
 * @ 2019.01.03     오지은         CSR-2019-0802 권한 체크 추가
 * @ 2023.05.06     박지영         CSR-2023-0614 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rmRecruitAprvMapper")
public interface RmRecruitAprvMapper {

	/** 위촉 결재 등록 */
	void registRmRecruitAprv(RmRecruitAprvVO vo) throws Exception;

	/** 위촉 결재 수정 */
	void modifyRmRecruitAprv(RmRecruitAprvVO vo) throws Exception;

	/** 위촉 결재 삭제 */
	void removeRmRecruitAprv(RmRecruitAprvVO vo) throws Exception;

	/** 위촉 결재 상세조회 */
	RmRecruitAprvVO retrieveRmRecruitAprv(RmRecruitAprvVO vo) throws Exception;

	/** 위촉 결재 목록조회 */
	List<?> retrieveRmRecruitAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 위촉 결재 목록 건수 */
	int retrieveRmRecruitAprvListCnt(CmmDefaultVO searchVO);

}
