package kr.co.nurilife.ccs.sm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : SmSmsTrgtService.java
 * @Description : 문자발송 처리대상 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     임재현         최초생성
 * @ 2018.11.15     이정민         CSR-2018-0559 조회조건 추가
 * @ 2019.10.20     권혁진         CSR-2019-0630 정렬순서 변경
 * @ 2020.05.02     오지은         CSR-2020-0245 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface SmSmsTrgtService {

	/**
	 * 문자발송 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmSmsTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertSmSmsTrgt(SmSmsTrgtVO vo) throws Exception;

	/**
	 * 문자발송 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmSmsTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void updateSmSmsTrgt(SmSmsTrgtVO vo) throws Exception;

	/**
	 * 문자발송 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmSmsTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteSmSmsTrgt(SmSmsTrgtVO vo) throws Exception;

	/**
	 * 문자발송 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmSmsTrgtVO
	 * @return 조회한 문자발송 처리대상
	 * @exception Exception
	 */
	SmSmsTrgtVO selectSmSmsTrgt(SmSmsTrgtVO vo) throws Exception;

	/**
	 * 문자발송 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 처리대상 목록
	 * @exception Exception
	 */
	List<?> selectSmSmsTrgtList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 문자발송 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 처리대상 총 갯수
	 * @exception
	 */
	int selectSmSmsTrgtListTotCnt(CmmDefaultVO searchVO);

}
