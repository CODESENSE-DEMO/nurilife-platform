package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcComplaintAtchService.java
 * @Description : 민원 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     오지은         최초생성
 * @ 2017.04.01     윤태식         CSR-2017-0501 화면 항목 변경
 * @ 2020.11.27     김성훈         CSR-2020-0059 금감원 지적사항 반영
 * @ 2021.12.20     조은비         CSR-2021-0600 컬럼 추가에 따른 수정
 * @ 2024.02.22     장혜린         CSR-2024-0670 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcComplaintAtchService {

	/**
	 * 민원 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcComplaintAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertVcComplaintAtch(VcComplaintAtchVO vo) throws Exception;

	/**
	 * 민원 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcComplaintAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void updateVcComplaintAtch(VcComplaintAtchVO vo) throws Exception;

	/**
	 * 민원 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcComplaintAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteVcComplaintAtch(VcComplaintAtchVO vo) throws Exception;

	/**
	 * 민원 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintAtchVO
	 * @return 조회한 민원 첨부
	 * @exception Exception
	 */
	VcComplaintAtchVO selectVcComplaintAtch(VcComplaintAtchVO vo) throws Exception;

	/**
	 * 민원 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 첨부 목록
	 * @exception Exception
	 */
	List<?> selectVcComplaintAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 민원 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 첨부 총 갯수
	 * @exception
	 */
	int selectVcComplaintAtchListTotCnt(CmmDefaultVO searchVO);

}
