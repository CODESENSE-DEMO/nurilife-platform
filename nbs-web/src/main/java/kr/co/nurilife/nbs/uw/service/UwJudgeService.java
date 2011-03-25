package kr.co.nurilife.nbs.uw.service;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.nbs.cmm.service.LoginVO;

/**
 * @Class Name : UwJudgeService.java
 * @Description : 청약 심사 Service
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     박지영        최초생성
 * @ 2017.10.16     정수진        심사 승인(approveJudge) 분리
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2011.03.02
 * @version 1.0
 */
public interface UwJudgeService {

	/**
	 * 청약 건을 자동 심사한다. (룰 판정 + 결과 저장 + 청약상태 변경)
	 * @param contNo 청약번호
	 * @param userId 처리자
	 * @return 심사 결과
	 */
	UwResultVO judge(String contNo, String userId) throws Exception;

	/**
	 * 심사 결과를 판정만 하고 저장하지 않는다. (화면 미리보기)
	 */
	UwResultVO simulate(String contNo) throws Exception;

	/**
	 * 심사역이 심사 결과를 승인한다. 심사자 등급별 승인 한도를 확인한다.
	 */
	void approveJudge(String contNo, LoginVO loginVO) throws Exception;

	/**
	 * 심사 권한 확인 (가입금액 대비 심사자 등급)
	 */
	boolean checkUwAuthority(String uwGradeCd, long sumAssured) throws Exception;

	/**
	 * 심사대기 목록
	 */
	List<Map<String, Object>> selectJudgeWaitList(Map<String, Object> param) throws Exception;
}
