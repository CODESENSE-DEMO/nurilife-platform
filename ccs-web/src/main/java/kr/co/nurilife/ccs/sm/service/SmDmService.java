package kr.co.nurilife.ccs.sm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : SmDmService.java
 * @Description : 우편발송 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     장혜린         최초생성
 * @ 2017.09.07     이정민         CSR-2017-0050 상품 개정 반영
 * @ 2019.07.06     오지은         CSR-2019-0032 컬럼 추가에 따른 수정
 * @ 2020.07.07     오지은         CSR-2020-0103 권한 체크 추가
 * @ 2024.12.12     권혁진         CSR-2024-0374 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface SmDmService {

	/**
	 * 우편발송을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmDmVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertSmDm(SmDmVO vo) throws Exception;

	/**
	 * 우편발송을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmDmVO
	 * @return void형
	 * @exception Exception
	 */
	void updateSmDm(SmDmVO vo) throws Exception;

	/**
	 * 우편발송을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmDmVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteSmDm(SmDmVO vo) throws Exception;

	/**
	 * 우편발송을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmVO
	 * @return 조회한 우편발송
	 * @exception Exception
	 */
	SmDmVO selectSmDm(SmDmVO vo) throws Exception;

	/**
	 * 우편발송 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 목록
	 * @exception Exception
	 */
	List<?> selectSmDmList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 우편발송 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 총 갯수
	 * @exception
	 */
	int selectSmDmListTotCnt(CmmDefaultVO searchVO);

}
