package kr.co.nurilife.fis.ap.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApPayReqHistService.java
 * @Description : 지급요청 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     권혁진         최초생성
 * @ 2013.04.07     박지영         CSR-2013-0182 검색조건 기본값 변경
 * @ 2022.08.09     신미경         CSR-2022-0280 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ApPayReqHistService {

	/**
	 * 지급요청 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApPayReqHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertApPayReqHist(ApPayReqHistVO vo) throws Exception;

	/**
	 * 지급요청 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApPayReqHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateApPayReqHist(ApPayReqHistVO vo) throws Exception;

	/**
	 * 지급요청 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApPayReqHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteApPayReqHist(ApPayReqHistVO vo) throws Exception;

	/**
	 * 지급요청 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApPayReqHistVO
	 * @return 조회한 지급요청 변경이력
	 * @exception Exception
	 */
	ApPayReqHistVO selectApPayReqHist(ApPayReqHistVO vo) throws Exception;

	/**
	 * 지급요청 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectApPayReqHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 지급요청 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 변경이력 총 갯수
	 * @exception
	 */
	int selectApPayReqHistListTotCnt(CmmDefaultVO searchVO);

}
