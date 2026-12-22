package kr.co.nurilife.cpt.py.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PyOnlinePayService.java
 * @Description : 온라인납입 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.10     최동욱         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PyOnlinePayService {

	/**
	 * 온라인납입을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyOnlinePayVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPyOnlinePay(PyOnlinePayVO vo) throws Exception;

	/**
	 * 온라인납입을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyOnlinePayVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPyOnlinePay(PyOnlinePayVO vo) throws Exception;

	/**
	 * 온라인납입을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyOnlinePayVO
	 * @return void형
	 * @exception Exception
	 */
	void removePyOnlinePay(PyOnlinePayVO vo) throws Exception;

	/**
	 * 온라인납입을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyOnlinePayVO
	 * @return 조회한 온라인납입
	 * @exception Exception
	 */
	PyOnlinePayVO retrievePyOnlinePay(PyOnlinePayVO vo) throws Exception;

	/**
	 * 온라인납입 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인납입 목록
	 * @exception Exception
	 */
	List<?> retrievePyOnlinePayList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 온라인납입 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인납입 총 갯수
	 * @exception
	 */
	int retrievePyOnlinePayListCnt(CmmDefaultVO searchVO);

}
