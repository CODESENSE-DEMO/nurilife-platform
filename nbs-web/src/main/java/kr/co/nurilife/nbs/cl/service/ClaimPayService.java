package kr.co.nurilife.nbs.cl.service;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.nbs.cmm.service.LoginVO;

/**
 * @Class Name : ClaimPayService.java
 * @Description : 보험금 지급 심사/계산 Service
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.06.13     신미경        최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2016.06.13
 * @version 1.0
 */
public interface ClaimPayService {

	/**
	 * 청구 건의 특약별 지급액을 계산한다. (저장 안 함)
	 * @return 특약별 지급 내역 [riderCd, riderNm, payAmt, deductAmt, reason]
	 */
	List<Map<String, Object>> calcClaim(String claimNo) throws Exception;

	/**
	 * 지급 결정 및 지급 내역 저장 (청구상태 40)
	 */
	long payClaim(String claimNo, LoginVO loginVO) throws Exception;

	/**
	 * 자동지급 대상 (소액 실손/입원 100만원 이하, 조사 불필요)
	 */
	List<Map<String, Object>> selectAutoPayList() throws Exception;
}
