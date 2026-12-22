package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ScFraudAlertAprvMapper.java
 * @Description : 이상거래탐지 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     서준호         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("scFraudAlertAprvMapper")
public interface ScFraudAlertAprvMapper {

	/** 이상거래탐지 결재 등록 */
	void registScFraudAlertAprv(ScFraudAlertAprvVO vo) throws Exception;

	/** 이상거래탐지 결재 수정 */
	void modifyScFraudAlertAprv(ScFraudAlertAprvVO vo) throws Exception;

	/** 이상거래탐지 결재 삭제 */
	void removeScFraudAlertAprv(ScFraudAlertAprvVO vo) throws Exception;

	/** 이상거래탐지 결재 상세조회 */
	ScFraudAlertAprvVO retrieveScFraudAlertAprv(ScFraudAlertAprvVO vo) throws Exception;

	/** 이상거래탐지 결재 목록조회 */
	List<?> retrieveScFraudAlertAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 이상거래탐지 결재 목록 건수 */
	int retrieveScFraudAlertAprvListCnt(CmmDefaultVO searchVO);

}
