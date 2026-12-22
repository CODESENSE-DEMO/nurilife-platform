package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcDisputeAtchService.java
 * @Description : 분쟁조정 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     윤태식         최초생성
 * @ 2015.01.01     강민호         CSR-2015-0031 권한 체크 추가
 * @ 2016.01.16     권혁진         CSR-2016-0793 화면 항목 변경
 * @ 2024.04.20     오지은         CSR-2024-0484 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcDisputeAtchService {

	/**
	 * 분쟁조정 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcDisputeAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertVcDisputeAtch(VcDisputeAtchVO vo) throws Exception;

	/**
	 * 분쟁조정 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcDisputeAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void updateVcDisputeAtch(VcDisputeAtchVO vo) throws Exception;

	/**
	 * 분쟁조정 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcDisputeAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteVcDisputeAtch(VcDisputeAtchVO vo) throws Exception;

	/**
	 * 분쟁조정 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeAtchVO
	 * @return 조회한 분쟁조정 첨부
	 * @exception Exception
	 */
	VcDisputeAtchVO selectVcDisputeAtch(VcDisputeAtchVO vo) throws Exception;

	/**
	 * 분쟁조정 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 첨부 목록
	 * @exception Exception
	 */
	List<?> selectVcDisputeAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 분쟁조정 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 첨부 총 갯수
	 * @exception
	 */
	int selectVcDisputeAtchListTotCnt(CmmDefaultVO searchVO);

}
