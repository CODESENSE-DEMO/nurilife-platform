package kr.co.nurilife.nbs.pa.service.impl;

import java.util.Map;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : PaSettleDAO.java
 * @Description : 계약유지 정산 DAO (Oracle 프로시저 CALLABLE)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.01     윤태식         최초생성
 * @ 2017.11.02     박지영         CSR-2017-0060 성능 개선(인덱스 힌트 추가)
 * @ 2019.11.06     박지영         CSR-2019-0646 예외처리 보완
 * @ 2022.11.23     권혁진         CSR-2022-0085 운영 오류 수정
 * @ 2023.02.19     오지은         CSR-2023-0392 페이징 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2016.05.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("paSettleDAO")
public class PaSettleDAO extends EgovAbstractMapper {

	public void callSurrenderCalc(Map<String, Object> param) throws Exception {
		selectOne("paSettleDAO.callSurrenderCalc", param);
	}

	public void callMaturityCalc(Map<String, Object> param) throws Exception {
		selectOne("paSettleDAO.callMaturityCalc", param);
	}

	public void callRevivalCalc(Map<String, Object> param) throws Exception {
		selectOne("paSettleDAO.callRevivalCalc", param);
	}
}
