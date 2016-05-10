package kr.co.nurilife.nbs.pm.service;

/**
 * @Class Name : PremiumCalcService.java
 * @Description : 보험료 계산 Service
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.09     강민호        최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2016.05.09
 * @version 1.0
 */
public interface PremiumCalcService {

	/**
	 * 보험료를 계산한다. (주계약 + 특약 - 할인 + 할증, 납입주기 환산, 10원 미만 절사)
	 */
	PmCalcVO calcPremium(PmCalcVO vo) throws Exception;

	/**
	 * 청약번호로 보험료를 다시 계산하고 청약에 반영한다. (심사 할증 반영용)
	 */
	PmCalcVO recalcContract(String contNo, String userId) throws Exception;

	/**
	 * 보험나이
	 */
	int calcInsAge(String birthDt, String contDt);
}
