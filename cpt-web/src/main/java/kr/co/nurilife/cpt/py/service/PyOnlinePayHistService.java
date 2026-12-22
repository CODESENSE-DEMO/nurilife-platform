package kr.co.nurilife.cpt.py.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PyOnlinePayHistService.java
 * @Description : 온라인납입 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     이정민         최초생성
 * @ 2023.07.07     김성훈         CSR-2023-0603 정렬순서 변경
 * @ 2024.04.27     신미경         CSR-2024-0853 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PyOnlinePayHistService {

	/**
	 * 온라인납입 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyOnlinePayHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPyOnlinePayHist(PyOnlinePayHistVO vo) throws Exception;

	/**
	 * 온라인납입 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyOnlinePayHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPyOnlinePayHist(PyOnlinePayHistVO vo) throws Exception;

	/**
	 * 온라인납입 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyOnlinePayHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removePyOnlinePayHist(PyOnlinePayHistVO vo) throws Exception;

	/**
	 * 온라인납입 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyOnlinePayHistVO
	 * @return 조회한 온라인납입 변경이력
	 * @exception Exception
	 */
	PyOnlinePayHistVO retrievePyOnlinePayHist(PyOnlinePayHistVO vo) throws Exception;

	/**
	 * 온라인납입 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인납입 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrievePyOnlinePayHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 온라인납입 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인납입 변경이력 총 갯수
	 * @exception
	 */
	int retrievePyOnlinePayHistListCnt(CmmDefaultVO searchVO);

}
