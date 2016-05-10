package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pa.service.PaEndorseVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PaEndorseMapper.java
 * @Description : 배서 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.03     강민호         최초생성
 * @ 2021.02.18     서준호         CSR-2021-0866 권한 체크 추가
 * @ 2021.10.13     윤태식         CSR-2021-0571 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2016.05.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("paEndorseMapper")
public interface PaEndorseMapper {

	/** 배서 등록 */
	void registPaEndorse(PaEndorseVO vo) throws Exception;

	/** 배서 수정 */
	void modifyPaEndorse(PaEndorseVO vo) throws Exception;

	/** 배서 삭제 */
	void removePaEndorse(PaEndorseVO vo) throws Exception;

	/** 배서 상세조회 */
	PaEndorseVO retrievePaEndorse(PaEndorseVO vo) throws Exception;

	/** 배서 목록조회 */
	List<?> retrievePaEndorseList(CmmDefaultVO searchVO) throws Exception;

	/** 배서 목록 건수 */
	int retrievePaEndorseListCnt(CmmDefaultVO searchVO);

}
