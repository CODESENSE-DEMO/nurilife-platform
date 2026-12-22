package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcRemedyAtchService.java
 * @Description : 개선과제 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     김성훈         최초생성
 * @ 2019.10.17     정수진         CSR-2019-0558 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcRemedyAtchService {

	/**
	 * 개선과제 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcRemedyAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertVcRemedyAtch(VcRemedyAtchVO vo) throws Exception;

	/**
	 * 개선과제 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcRemedyAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void updateVcRemedyAtch(VcRemedyAtchVO vo) throws Exception;

	/**
	 * 개선과제 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcRemedyAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteVcRemedyAtch(VcRemedyAtchVO vo) throws Exception;

	/**
	 * 개선과제 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcRemedyAtchVO
	 * @return 조회한 개선과제 첨부
	 * @exception Exception
	 */
	VcRemedyAtchVO selectVcRemedyAtch(VcRemedyAtchVO vo) throws Exception;

	/**
	 * 개선과제 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 첨부 목록
	 * @exception Exception
	 */
	List<?> selectVcRemedyAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 개선과제 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 첨부 총 갯수
	 * @exception
	 */
	int selectVcRemedyAtchListTotCnt(CmmDefaultVO searchVO);

}
