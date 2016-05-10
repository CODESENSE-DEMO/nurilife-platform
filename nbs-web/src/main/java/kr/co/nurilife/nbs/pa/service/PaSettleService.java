package kr.co.nurilife.nbs.pa.service;

import java.util.Map;

/**
 * @Class Name : PaSettleService.java
 * @Description : 계약유지 정산 Service (DB 프로시저 호출)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.18     신미경         최초생성
 * @ 2017.02.16     신미경         CSR-2017-0840 페이징 오류 수정
 * @ 2017.11.23     최동욱         CSR-2017-0894 차세대 전환 대응
 * @ 2022.01.18     서준호         CSR-2022-0869 정렬순서 변경
 * @ 2022.08.14     임재현         CSR-2022-0007 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2016.05.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PaSettleService {

	/** 해약환급금 (DB 프로시저 PKG_PA_SETTLE.PRC_SURRENDER_CALC) */
	Map<String, Object> calcSurrender(String contNo, String baseDt) throws Exception;

	/** 만기환급금 (PKG_PA_SETTLE.PRC_MATURITY_CALC) */
	Map<String, Object> calcMaturity(String contNo) throws Exception;

	/** 부활 미납보험료 (PKG_PA_SETTLE.PRC_REVIVAL_CALC) */
	Map<String, Object> calcRevival(String contNo, String fromDt) throws Exception;
}
