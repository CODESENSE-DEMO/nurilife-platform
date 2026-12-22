package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ScFraudAlertNotiMapper.java
 * @Description : 이상거래탐지 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     정수진         최초생성
 * @ 2019.11.03     한승우         CSR-2019-0377 조회조건 추가
 * @ 2019.12.24     서준호         CSR-2019-0044 상품 개정 반영
 * @ 2020.03.28     윤태식         CSR-2020-0530 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("scFraudAlertNotiMapper")
public interface ScFraudAlertNotiMapper {

	/** 이상거래탐지 통지 등록 */
	void registScFraudAlertNoti(ScFraudAlertNotiVO vo) throws Exception;

	/** 이상거래탐지 통지 수정 */
	void modifyScFraudAlertNoti(ScFraudAlertNotiVO vo) throws Exception;

	/** 이상거래탐지 통지 삭제 */
	void removeScFraudAlertNoti(ScFraudAlertNotiVO vo) throws Exception;

	/** 이상거래탐지 통지 상세조회 */
	ScFraudAlertNotiVO retrieveScFraudAlertNoti(ScFraudAlertNotiVO vo) throws Exception;

	/** 이상거래탐지 통지 목록조회 */
	List<?> retrieveScFraudAlertNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 이상거래탐지 통지 목록 건수 */
	int retrieveScFraudAlertNotiListCnt(CmmDefaultVO searchVO);

}
