package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcVocOpinionHistService.java
 * @Description : 고객의소리 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     윤태식         최초생성
 * @ 2018.06.21     임재현         CSR-2018-0858 정렬순서 변경
 * @ 2018.11.06     권혁진         CSR-2018-0430 개인정보 마스킹 적용
 * @ 2019.11.20     신미경         CSR-2019-0642 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcVocOpinionHistService {

	/**
	 * 고객의소리 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcVocOpinionHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertVcVocOpinionHist(VcVocOpinionHistVO vo) throws Exception;

	/**
	 * 고객의소리 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcVocOpinionHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateVcVocOpinionHist(VcVocOpinionHistVO vo) throws Exception;

	/**
	 * 고객의소리 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcVocOpinionHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteVcVocOpinionHist(VcVocOpinionHistVO vo) throws Exception;

	/**
	 * 고객의소리 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionHistVO
	 * @return 조회한 고객의소리 변경이력
	 * @exception Exception
	 */
	VcVocOpinionHistVO selectVcVocOpinionHist(VcVocOpinionHistVO vo) throws Exception;

	/**
	 * 고객의소리 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectVcVocOpinionHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객의소리 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 변경이력 총 갯수
	 * @exception
	 */
	int selectVcVocOpinionHistListTotCnt(CmmDefaultVO searchVO);

}
