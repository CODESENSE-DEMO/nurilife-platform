package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfAwardAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfAwardAprvMapper.java
 * @Description : 시상 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.02     최동욱         최초생성
 * @ 2016.05.15     최동욱         CSR-2016-0765 예외처리 보완
 * @ 2017.02.11     윤태식         CSR-2017-0157 컬럼 추가에 따른 수정
 * @ 2017.09.06     박지영         CSR-2017-0238 성능 개선(인덱스 힌트 추가)
 * @ 2019.04.18     신미경         CSR-2019-0439 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfAwardAprvMapper")
public interface PfAwardAprvMapper {

	/** 시상 결재 등록 */
	void registPfAwardAprv(PfAwardAprvVO vo) throws Exception;

	/** 시상 결재 수정 */
	void modifyPfAwardAprv(PfAwardAprvVO vo) throws Exception;

	/** 시상 결재 삭제 */
	void removePfAwardAprv(PfAwardAprvVO vo) throws Exception;

	/** 시상 결재 상세조회 */
	PfAwardAprvVO retrievePfAwardAprv(PfAwardAprvVO vo) throws Exception;

	/** 시상 결재 목록조회 */
	List<?> retrievePfAwardAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 시상 결재 목록 건수 */
	int retrievePfAwardAprvListCnt(CmmDefaultVO searchVO);

}
