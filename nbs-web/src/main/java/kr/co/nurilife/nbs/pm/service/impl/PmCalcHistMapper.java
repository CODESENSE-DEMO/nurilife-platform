package kr.co.nurilife.nbs.pm.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pm.service.PmCalcHistVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PmCalcHistMapper.java
 * @Description : 보험료계산이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.09     서준호         최초생성
 * @ 2020.07.02     임재현         CSR-2020-0897 개인정보 마스킹 적용
 * @ 2022.02.08     오지은         CSR-2022-0468 화면 항목 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (서준호)
 * @since 2016.05.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pmCalcHistMapper")
public interface PmCalcHistMapper {

	/** 보험료계산이력 등록 */
	void registPmCalcHist(PmCalcHistVO vo) throws Exception;

	/** 보험료계산이력 수정 */
	void modifyPmCalcHist(PmCalcHistVO vo) throws Exception;

	/** 보험료계산이력 삭제 */
	void removePmCalcHist(PmCalcHistVO vo) throws Exception;

	/** 보험료계산이력 상세조회 */
	PmCalcHistVO retrievePmCalcHist(PmCalcHistVO vo) throws Exception;

	/** 보험료계산이력 목록조회 */
	List<?> retrievePmCalcHistList(CmmDefaultVO searchVO) throws Exception;

	/** 보험료계산이력 목록 건수 */
	int retrievePmCalcHistListCnt(CmmDefaultVO searchVO);

}
