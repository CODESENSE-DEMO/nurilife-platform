package kr.co.nurilife.nbs.rc.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : RcAutoTransferService.java
 * @Description : 자동이체 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.26     장혜린         최초생성
 * @ 2018.06.20     임재현         CSR-2018-0721 정렬순서 변경
 * @ 2021.08.02     임재현         CSR-2021-0652 권한 체크 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2016.05.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RcAutoTransferService {

	/**
	 * 자동이체을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RcAutoTransferVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRcAutoTransfer(RcAutoTransferVO vo) throws Exception;

	/**
	 * 자동이체을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RcAutoTransferVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRcAutoTransfer(RcAutoTransferVO vo) throws Exception;

	/**
	 * 자동이체을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RcAutoTransferVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRcAutoTransfer(RcAutoTransferVO vo) throws Exception;

	/**
	 * 자동이체을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RcAutoTransferVO
	 * @return 조회한 자동이체
	 * @exception Exception
	 */
	RcAutoTransferVO retrieveRcAutoTransfer(RcAutoTransferVO vo) throws Exception;

	/**
	 * 자동이체 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체 목록
	 * @exception Exception
	 */
	List<?> retrieveRcAutoTransferList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 자동이체 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체 총 갯수
	 * @exception
	 */
	int retrieveRcAutoTransferListCnt(CmmDefaultVO searchVO);

}
