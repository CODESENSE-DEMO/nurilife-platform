package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcVocOpinionService.java
 * @Description : 고객의소리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.19     임재현         최초생성
 * @ 2015.03.06     김성훈         CSR-2015-0870 금감원 지적사항 반영
 * @ 2019.11.08     오지은         CSR-2019-0781 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcVocOpinionService {

	/**
	 * 고객의소리을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcVocOpinionVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertVcVocOpinion(VcVocOpinionVO vo) throws Exception;

	/**
	 * 고객의소리을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcVocOpinionVO
	 * @return void형
	 * @exception Exception
	 */
	void updateVcVocOpinion(VcVocOpinionVO vo) throws Exception;

	/**
	 * 고객의소리을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcVocOpinionVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteVcVocOpinion(VcVocOpinionVO vo) throws Exception;

	/**
	 * 고객의소리을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionVO
	 * @return 조회한 고객의소리
	 * @exception Exception
	 */
	VcVocOpinionVO selectVcVocOpinion(VcVocOpinionVO vo) throws Exception;

	/**
	 * 고객의소리 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 목록
	 * @exception Exception
	 */
	List<?> selectVcVocOpinionList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객의소리 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 총 갯수
	 * @exception
	 */
	int selectVcVocOpinionListTotCnt(CmmDefaultVO searchVO);

}
