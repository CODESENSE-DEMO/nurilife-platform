package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcDisputeService.java
 * @Description : 분쟁조정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     조은비         최초생성
 * @ 2017.01.06     이정민         CSR-2017-0016 페이징 오류 수정
 * @ 2018.06.15     김성훈         CSR-2018-0292 권한 체크 추가
 * @ 2020.11.16     장혜린         CSR-2020-0594 성능 개선(인덱스 힌트 추가)
 * @ 2023.05.21     정수진         CSR-2023-0714 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcDisputeService {

	/**
	 * 분쟁조정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcDisputeVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertVcDispute(VcDisputeVO vo) throws Exception;

	/**
	 * 분쟁조정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcDisputeVO
	 * @return void형
	 * @exception Exception
	 */
	void updateVcDispute(VcDisputeVO vo) throws Exception;

	/**
	 * 분쟁조정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcDisputeVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteVcDispute(VcDisputeVO vo) throws Exception;

	/**
	 * 분쟁조정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeVO
	 * @return 조회한 분쟁조정
	 * @exception Exception
	 */
	VcDisputeVO selectVcDispute(VcDisputeVO vo) throws Exception;

	/**
	 * 분쟁조정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 목록
	 * @exception Exception
	 */
	List<?> selectVcDisputeList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 분쟁조정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 총 갯수
	 * @exception
	 */
	int selectVcDisputeListTotCnt(CmmDefaultVO searchVO);

}
