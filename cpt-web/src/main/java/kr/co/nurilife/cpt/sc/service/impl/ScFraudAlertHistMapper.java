package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ScFraudAlertHistMapper.java
 * @Description : 이상거래탐지 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.16     권혁진         최초생성
 * @ 2020.04.02     윤태식         CSR-2020-0001 화면 항목 변경
 * @ 2021.10.19     황보람         CSR-2021-0028 차세대 전환 대응
 * @ 2023.03.02     황보람         CSR-2023-0383 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("scFraudAlertHistMapper")
public interface ScFraudAlertHistMapper {

	/** 이상거래탐지 변경이력 등록 */
	void registScFraudAlertHist(ScFraudAlertHistVO vo) throws Exception;

	/** 이상거래탐지 변경이력 수정 */
	void modifyScFraudAlertHist(ScFraudAlertHistVO vo) throws Exception;

	/** 이상거래탐지 변경이력 삭제 */
	void removeScFraudAlertHist(ScFraudAlertHistVO vo) throws Exception;

	/** 이상거래탐지 변경이력 상세조회 */
	ScFraudAlertHistVO retrieveScFraudAlertHist(ScFraudAlertHistVO vo) throws Exception;

	/** 이상거래탐지 변경이력 목록조회 */
	List<?> retrieveScFraudAlertHistList(CmmDefaultVO searchVO) throws Exception;

	/** 이상거래탐지 변경이력 목록 건수 */
	int retrieveScFraudAlertHistListCnt(CmmDefaultVO searchVO);

}
