package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pa.service.PaSurrenderVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PaSurrenderMapper.java
 * @Description : 해약 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.06     한승우         최초생성
 * @ 2019.01.07     조은비         CSR-2019-0647 컬럼 추가에 따른 수정
 * @ 2023.03.26     이정민         CSR-2023-0723 불필요 로그 정리
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2016.05.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("paSurrenderMapper")
public interface PaSurrenderMapper {

	/** 해약 등록 */
	void registPaSurrender(PaSurrenderVO vo) throws Exception;

	/** 해약 수정 */
	void modifyPaSurrender(PaSurrenderVO vo) throws Exception;

	/** 해약 삭제 */
	void removePaSurrender(PaSurrenderVO vo) throws Exception;

	/** 해약 상세조회 */
	PaSurrenderVO retrievePaSurrender(PaSurrenderVO vo) throws Exception;

	/** 해약 목록조회 */
	List<?> retrievePaSurrenderList(CmmDefaultVO searchVO) throws Exception;

	/** 해약 목록 건수 */
	int retrievePaSurrenderListCnt(CmmDefaultVO searchVO);

}
