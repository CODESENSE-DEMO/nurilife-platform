package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcVocOpinionAtchService.java
 * @Description : 고객의소리 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     권혁진         최초생성
 * @ 2015.06.09     정수진         CSR-2015-0641 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcVocOpinionAtchService {

	/**
	 * 고객의소리 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcVocOpinionAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertVcVocOpinionAtch(VcVocOpinionAtchVO vo) throws Exception;

	/**
	 * 고객의소리 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcVocOpinionAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void updateVcVocOpinionAtch(VcVocOpinionAtchVO vo) throws Exception;

	/**
	 * 고객의소리 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcVocOpinionAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteVcVocOpinionAtch(VcVocOpinionAtchVO vo) throws Exception;

	/**
	 * 고객의소리 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionAtchVO
	 * @return 조회한 고객의소리 첨부
	 * @exception Exception
	 */
	VcVocOpinionAtchVO selectVcVocOpinionAtch(VcVocOpinionAtchVO vo) throws Exception;

	/**
	 * 고객의소리 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 첨부 목록
	 * @exception Exception
	 */
	List<?> selectVcVocOpinionAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객의소리 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 첨부 총 갯수
	 * @exception
	 */
	int selectVcVocOpinionAtchListTotCnt(CmmDefaultVO searchVO);

}
