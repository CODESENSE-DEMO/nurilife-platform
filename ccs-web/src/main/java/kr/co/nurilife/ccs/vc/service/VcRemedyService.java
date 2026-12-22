package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcRemedyService.java
 * @Description : 개선과제 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.28     이정민         최초생성
 * @ 2015.08.16     정수진         CSR-2015-0873 권한 체크 추가
 * @ 2015.10.24     정수진         CSR-2015-0281 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcRemedyService {

	/**
	 * 개선과제을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcRemedyVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertVcRemedy(VcRemedyVO vo) throws Exception;

	/**
	 * 개선과제을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcRemedyVO
	 * @return void형
	 * @exception Exception
	 */
	void updateVcRemedy(VcRemedyVO vo) throws Exception;

	/**
	 * 개선과제을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcRemedyVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteVcRemedy(VcRemedyVO vo) throws Exception;

	/**
	 * 개선과제을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcRemedyVO
	 * @return 조회한 개선과제
	 * @exception Exception
	 */
	VcRemedyVO selectVcRemedy(VcRemedyVO vo) throws Exception;

	/**
	 * 개선과제 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 목록
	 * @exception Exception
	 */
	List<?> selectVcRemedyList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 개선과제 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 총 갯수
	 * @exception
	 */
	int selectVcRemedyListTotCnt(CmmDefaultVO searchVO);

}
