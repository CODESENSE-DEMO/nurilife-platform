package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcDisputeHistService.java
 * @Description : 분쟁조정 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     서준호         최초생성
 * @ 2018.11.16     서준호         CSR-2018-0749 금감원 지적사항 반영
 * @ 2023.10.28     최동욱         CSR-2023-0168 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcDisputeHistService {

	/**
	 * 분쟁조정 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcDisputeHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertVcDisputeHist(VcDisputeHistVO vo) throws Exception;

	/**
	 * 분쟁조정 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcDisputeHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateVcDisputeHist(VcDisputeHistVO vo) throws Exception;

	/**
	 * 분쟁조정 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcDisputeHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteVcDisputeHist(VcDisputeHistVO vo) throws Exception;

	/**
	 * 분쟁조정 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeHistVO
	 * @return 조회한 분쟁조정 변경이력
	 * @exception Exception
	 */
	VcDisputeHistVO selectVcDisputeHist(VcDisputeHistVO vo) throws Exception;

	/**
	 * 분쟁조정 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectVcDisputeHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 분쟁조정 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 변경이력 총 갯수
	 * @exception
	 */
	int selectVcDisputeHistListTotCnt(CmmDefaultVO searchVO);

}
