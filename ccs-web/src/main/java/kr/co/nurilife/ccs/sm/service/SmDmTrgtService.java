package kr.co.nurilife.ccs.sm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : SmDmTrgtService.java
 * @Description : 우편발송 처리대상 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.16     서준호         최초생성
 * @ 2019.07.06     강민호         CSR-2019-0427 조회조건 추가
 * @ 2021.07.23     윤태식         CSR-2021-0747 컬럼 추가에 따른 수정
 * @ 2022.02.22     장혜린         CSR-2022-0043 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface SmDmTrgtService {

	/**
	 * 우편발송 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmDmTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertSmDmTrgt(SmDmTrgtVO vo) throws Exception;

	/**
	 * 우편발송 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmDmTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void updateSmDmTrgt(SmDmTrgtVO vo) throws Exception;

	/**
	 * 우편발송 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmDmTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteSmDmTrgt(SmDmTrgtVO vo) throws Exception;

	/**
	 * 우편발송 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmTrgtVO
	 * @return 조회한 우편발송 처리대상
	 * @exception Exception
	 */
	SmDmTrgtVO selectSmDmTrgt(SmDmTrgtVO vo) throws Exception;

	/**
	 * 우편발송 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 처리대상 목록
	 * @exception Exception
	 */
	List<?> selectSmDmTrgtList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 우편발송 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 처리대상 총 갯수
	 * @exception
	 */
	int selectSmDmTrgtListTotCnt(CmmDefaultVO searchVO);

}
