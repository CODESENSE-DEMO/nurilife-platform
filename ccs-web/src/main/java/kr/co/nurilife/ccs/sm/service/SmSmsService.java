package kr.co.nurilife.ccs.sm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : SmSmsService.java
 * @Description : 문자발송 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.23     임재현         최초생성
 * @ 2014.05.12     신미경         CSR-2014-0205 페이징 오류 수정
 * @ 2017.02.22     신미경         CSR-2017-0649 신규 상품 대응
 * @ 2021.07.16     장혜린         CSR-2021-0283 불필요 로그 정리
 * @ 2022.05.22     이정민         CSR-2022-0537 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface SmSmsService {

	/**
	 * 문자발송을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmSmsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertSmSms(SmSmsVO vo) throws Exception;

	/**
	 * 문자발송을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmSmsVO
	 * @return void형
	 * @exception Exception
	 */
	void updateSmSms(SmSmsVO vo) throws Exception;

	/**
	 * 문자발송을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmSmsVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteSmSms(SmSmsVO vo) throws Exception;

	/**
	 * 문자발송을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmSmsVO
	 * @return 조회한 문자발송
	 * @exception Exception
	 */
	SmSmsVO selectSmSms(SmSmsVO vo) throws Exception;

	/**
	 * 문자발송 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 목록
	 * @exception Exception
	 */
	List<?> selectSmSmsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 문자발송 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 총 갯수
	 * @exception
	 */
	int selectSmSmsListTotCnt(CmmDefaultVO searchVO);

}
