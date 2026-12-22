package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ScFraudAlertMapper.java
 * @Description : 이상거래탐지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.24     조은비         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("scFraudAlertMapper")
public interface ScFraudAlertMapper {

	/** 이상거래탐지 등록 */
	void registScFraudAlert(ScFraudAlertVO vo) throws Exception;

	/** 이상거래탐지 수정 */
	void modifyScFraudAlert(ScFraudAlertVO vo) throws Exception;

	/** 이상거래탐지 삭제 */
	void removeScFraudAlert(ScFraudAlertVO vo) throws Exception;

	/** 이상거래탐지 상세조회 */
	ScFraudAlertVO retrieveScFraudAlert(ScFraudAlertVO vo) throws Exception;

	/** 이상거래탐지 목록조회 */
	List<?> retrieveScFraudAlertList(CmmDefaultVO searchVO) throws Exception;

	/** 이상거래탐지 목록 건수 */
	int retrieveScFraudAlertListCnt(CmmDefaultVO searchVO);

}
