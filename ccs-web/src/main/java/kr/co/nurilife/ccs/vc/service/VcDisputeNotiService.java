package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcDisputeNotiService.java
 * @Description : 분쟁조정 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     윤태식         최초생성
 * @ 2024.12.14     신미경         CSR-2024-0684 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcDisputeNotiService {

	/**
	 * 분쟁조정 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcDisputeNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertVcDisputeNoti(VcDisputeNotiVO vo) throws Exception;

	/**
	 * 분쟁조정 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcDisputeNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void updateVcDisputeNoti(VcDisputeNotiVO vo) throws Exception;

	/**
	 * 분쟁조정 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcDisputeNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteVcDisputeNoti(VcDisputeNotiVO vo) throws Exception;

	/**
	 * 분쟁조정 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeNotiVO
	 * @return 조회한 분쟁조정 통지
	 * @exception Exception
	 */
	VcDisputeNotiVO selectVcDisputeNoti(VcDisputeNotiVO vo) throws Exception;

	/**
	 * 분쟁조정 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 통지 목록
	 * @exception Exception
	 */
	List<?> selectVcDisputeNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 분쟁조정 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 통지 총 갯수
	 * @exception
	 */
	int selectVcDisputeNotiListTotCnt(CmmDefaultVO searchVO);

}
