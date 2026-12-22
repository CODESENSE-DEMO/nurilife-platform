package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlAccountService.java
 * @Description : 계정과목 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     임재현         최초생성
 * @ 2016.07.16     박지영         CSR-2016-0014 조회조건 추가
 * @ 2016.11.21     정수진         CSR-2016-0459 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlAccountService {

	/**
	 * 계정과목을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlAccountVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlAccount(GlAccountVO vo) throws Exception;

	/**
	 * 계정과목을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlAccountVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlAccount(GlAccountVO vo) throws Exception;

	/**
	 * 계정과목을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlAccountVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlAccount(GlAccountVO vo) throws Exception;

	/**
	 * 계정과목을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountVO
	 * @return 조회한 계정과목
	 * @exception Exception
	 */
	GlAccountVO selectGlAccount(GlAccountVO vo) throws Exception;

	/**
	 * 계정과목 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 목록
	 * @exception Exception
	 */
	List<?> selectGlAccountList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계정과목 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 총 갯수
	 * @exception
	 */
	int selectGlAccountListTotCnt(CmmDefaultVO searchVO);

}
