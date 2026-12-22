package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ScFraudAlertErrMapper.java
 * @Description : 이상거래탐지 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     이정민         최초생성
 * @ 2019.02.02     김성훈         CSR-2019-0691 성능 개선(인덱스 힌트 추가)
 * @ 2022.06.22     윤태식         CSR-2022-0552 검색조건 기본값 변경
 * @ 2024.02.16     황보람         CSR-2024-0892 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("scFraudAlertErrMapper")
public interface ScFraudAlertErrMapper {

	/** 이상거래탐지 오류 등록 */
	void registScFraudAlertErr(ScFraudAlertErrVO vo) throws Exception;

	/** 이상거래탐지 오류 수정 */
	void modifyScFraudAlertErr(ScFraudAlertErrVO vo) throws Exception;

	/** 이상거래탐지 오류 삭제 */
	void removeScFraudAlertErr(ScFraudAlertErrVO vo) throws Exception;

	/** 이상거래탐지 오류 상세조회 */
	ScFraudAlertErrVO retrieveScFraudAlertErr(ScFraudAlertErrVO vo) throws Exception;

	/** 이상거래탐지 오류 목록조회 */
	List<?> retrieveScFraudAlertErrList(CmmDefaultVO searchVO) throws Exception;

	/** 이상거래탐지 오류 목록 건수 */
	int retrieveScFraudAlertErrListCnt(CmmDefaultVO searchVO);

}
