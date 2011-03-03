package kr.co.nurilife.nbs.cmm.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractDAO;

/**
 * @Class Name : CmmStatDAO.java
 * @Description : 통계/리포트 DAO (iBatis 2, 1차 구축)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.08     김성훈         최초생성
 * @ 2019.01.11     윤태식         CSR-2019-0534 불필요 로그 정리
 * @ 2019.09.28     황보람         CSR-2019-0707 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (김성훈)
 * @since 2011.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cmmStatDAO")
public class CmmStatDAO extends EgovAbstractDAO {

	/**
	 * 월간 상품별 실적 (iBatis 2)
	 */
	@SuppressWarnings("unchecked")
	public List<Map<String, Object>> selectMonthlyReport(Map<String, Object> param) throws Exception {
		return (List<Map<String, Object>>) list("CmmStat.selectMonthlyReport", param);
	}

	@SuppressWarnings("unchecked")
	public List<Map<String, Object>> selectCodeList(String codeId) throws Exception {
		return (List<Map<String, Object>>) list("CmmStat.selectCodeList", codeId);
	}
}
