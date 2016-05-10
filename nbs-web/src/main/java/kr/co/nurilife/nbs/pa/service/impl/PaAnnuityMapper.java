package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pa.service.PaAnnuityVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PaAnnuityMapper.java
 * @Description : 연금지급 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.12     오지은         최초생성
 * @ 2020.04.15     김성훈         CSR-2020-0169 예외처리 보완
 * @ 2024.04.05     오지은         CSR-2024-0117 조회조건 추가
 * @ 2024.04.08     이정민         CSR-2024-0043 신규 상품 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2016.05.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("paAnnuityMapper")
public interface PaAnnuityMapper {

	/** 연금지급 등록 */
	void registPaAnnuity(PaAnnuityVO vo) throws Exception;

	/** 연금지급 수정 */
	void modifyPaAnnuity(PaAnnuityVO vo) throws Exception;

	/** 연금지급 삭제 */
	void removePaAnnuity(PaAnnuityVO vo) throws Exception;

	/** 연금지급 상세조회 */
	PaAnnuityVO retrievePaAnnuity(PaAnnuityVO vo) throws Exception;

	/** 연금지급 목록조회 */
	List<?> retrievePaAnnuityList(CmmDefaultVO searchVO) throws Exception;

	/** 연금지급 목록 건수 */
	int retrievePaAnnuityListCnt(CmmDefaultVO searchVO);

}
