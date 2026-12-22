package kr.co.nurilife.sfa.rm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RmDismissReconService.java
 * @Description : 해촉 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     박지영         최초생성
 * @ 2022.12.10     정수진         CSR-2022-0004 상품 개정 반영
 * @ 2024.08.20     장혜린         CSR-2024-0838 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RmDismissReconService {

	/**
	 * 해촉 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmDismissReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRmDismissRecon(RmDismissReconVO vo) throws Exception;

	/**
	 * 해촉 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmDismissReconVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRmDismissRecon(RmDismissReconVO vo) throws Exception;

	/**
	 * 해촉 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmDismissReconVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRmDismissRecon(RmDismissReconVO vo) throws Exception;

	/**
	 * 해촉 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmDismissReconVO
	 * @return 조회한 해촉 대사
	 * @exception Exception
	 */
	RmDismissReconVO retrieveRmDismissRecon(RmDismissReconVO vo) throws Exception;

	/**
	 * 해촉 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해촉 대사 목록
	 * @exception Exception
	 */
	List<?> retrieveRmDismissReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 해촉 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해촉 대사 총 갯수
	 * @exception
	 */
	int retrieveRmDismissReconListCnt(CmmDefaultVO searchVO);

}
