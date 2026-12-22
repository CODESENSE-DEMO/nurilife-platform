package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcComplaintDtlService.java
 * @Description : 민원 상세 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     황보람         최초생성
 * @ 2016.07.15     서준호         CSR-2016-0176 페이징 오류 수정
 * @ 2024.06.12     김성훈         CSR-2024-0648 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcComplaintDtlService {

	/**
	 * 민원 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcComplaintDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertVcComplaintDtl(VcComplaintDtlVO vo) throws Exception;

	/**
	 * 민원 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcComplaintDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void updateVcComplaintDtl(VcComplaintDtlVO vo) throws Exception;

	/**
	 * 민원 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcComplaintDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteVcComplaintDtl(VcComplaintDtlVO vo) throws Exception;

	/**
	 * 민원 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintDtlVO
	 * @return 조회한 민원 상세
	 * @exception Exception
	 */
	VcComplaintDtlVO selectVcComplaintDtl(VcComplaintDtlVO vo) throws Exception;

	/**
	 * 민원 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 상세 목록
	 * @exception Exception
	 */
	List<?> selectVcComplaintDtlList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 민원 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 상세 총 갯수
	 * @exception
	 */
	int selectVcComplaintDtlListTotCnt(CmmDefaultVO searchVO);

}
