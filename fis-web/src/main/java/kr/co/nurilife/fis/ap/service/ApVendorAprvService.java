package kr.co.nurilife.fis.ap.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApVendorAprvService.java
 * @Description : 거래처 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.11     임재현         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ApVendorAprvService {

	/**
	 * 거래처 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApVendorAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertApVendorAprv(ApVendorAprvVO vo) throws Exception;

	/**
	 * 거래처 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApVendorAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void updateApVendorAprv(ApVendorAprvVO vo) throws Exception;

	/**
	 * 거래처 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApVendorAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteApVendorAprv(ApVendorAprvVO vo) throws Exception;

	/**
	 * 거래처 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApVendorAprvVO
	 * @return 조회한 거래처 결재
	 * @exception Exception
	 */
	ApVendorAprvVO selectApVendorAprv(ApVendorAprvVO vo) throws Exception;

	/**
	 * 거래처 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 결재 목록
	 * @exception Exception
	 */
	List<?> selectApVendorAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 거래처 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 결재 총 갯수
	 * @exception
	 */
	int selectApVendorAprvListTotCnt(CmmDefaultVO searchVO);

}
