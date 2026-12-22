package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcComplaintService.java
 * @Description : 민원 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.28     신미경         최초생성
 * @ 2017.01.11     정수진         CSR-2017-0690 페이징 오류 수정
 * @ 2022.08.06     권혁진         CSR-2022-0075 검색조건 기본값 변경
 * @ 2024.09.28     임재현         CSR-2024-0824 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (신미경)
 * @since 2013.09.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcComplaintService {

	/**
	 * 민원을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcComplaintVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertVcComplaint(VcComplaintVO vo) throws Exception;

	/**
	 * 민원을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcComplaintVO
	 * @return void형
	 * @exception Exception
	 */
	void updateVcComplaint(VcComplaintVO vo) throws Exception;

	/**
	 * 민원을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcComplaintVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteVcComplaint(VcComplaintVO vo) throws Exception;

	/**
	 * 민원을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintVO
	 * @return 조회한 민원
	 * @exception Exception
	 */
	VcComplaintVO selectVcComplaint(VcComplaintVO vo) throws Exception;

	/**
	 * 민원 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 목록
	 * @exception Exception
	 */
	List<?> selectVcComplaintList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 민원 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 총 갯수
	 * @exception
	 */
	int selectVcComplaintListTotCnt(CmmDefaultVO searchVO);

}
