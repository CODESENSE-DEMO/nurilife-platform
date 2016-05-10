package kr.co.nurilife.nbs.pa.service.impl;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaSettleService;

import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaSettleServiceImpl.java
 * @Description : 계약유지 정산 ServiceImpl
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.23     장혜린         최초생성
 * @ 2023.04.17     신미경         CSR-2023-0416 검색조건 기본값 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2016.05.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paSettleService")
public class PaSettleServiceImpl extends EgovAbstractServiceImpl implements PaSettleService {

	@Resource(name = "paSettleDAO")
	private PaSettleDAO paSettleDAO;

	@Override
	public Map<String, Object> calcSurrender(String contNo, String baseDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("contNo", contNo);
		param.put("baseDt", baseDt);
		paSettleDAO.callSurrenderCalc(param);
		// 프로시저가 예외를 삼키면 OUT 값이 null 로 온다
		if (param.get("resultCd") == null) {
			param.put("resultCd", "0000");
		}
		return param;
	}

	@Override
	public Map<String, Object> calcMaturity(String contNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("contNo", contNo);
		paSettleDAO.callMaturityCalc(param);
		return param;
	}

	@Override
	public Map<String, Object> calcRevival(String contNo, String fromDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("contNo", contNo);
		param.put("fromDt", fromDt);
		paSettleDAO.callRevivalCalc(param);
		return param;
	}
}
