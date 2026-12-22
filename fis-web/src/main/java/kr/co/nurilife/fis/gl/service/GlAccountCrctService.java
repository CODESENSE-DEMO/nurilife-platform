package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlAccountCrctService.java
 * @Description : 계정과목 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.19     윤태식         최초생성
 * @ 2015.05.05     임재현         CSR-2015-0401 개인정보 마스킹 적용
 * @ 2024.01.10     장혜린         CSR-2024-0211 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlAccountCrctService {

	/**
	 * 계정과목 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlAccountCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlAccountCrct(GlAccountCrctVO vo) throws Exception;

	/**
	 * 계정과목 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlAccountCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlAccountCrct(GlAccountCrctVO vo) throws Exception;

	/**
	 * 계정과목 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlAccountCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlAccountCrct(GlAccountCrctVO vo) throws Exception;

	/**
	 * 계정과목 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountCrctVO
	 * @return 조회한 계정과목 정정
	 * @exception Exception
	 */
	GlAccountCrctVO selectGlAccountCrct(GlAccountCrctVO vo) throws Exception;

	/**
	 * 계정과목 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 정정 목록
	 * @exception Exception
	 */
	List<?> selectGlAccountCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계정과목 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 정정 총 갯수
	 * @exception
	 */
	int selectGlAccountCrctListTotCnt(CmmDefaultVO searchVO);

}
