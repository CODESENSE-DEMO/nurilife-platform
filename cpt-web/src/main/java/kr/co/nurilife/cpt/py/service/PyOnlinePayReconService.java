package kr.co.nurilife.cpt.py.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PyOnlinePayReconService.java
 * @Description : 온라인납입 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     권혁진         최초생성
 * @ 2024.12.18     김성훈         CSR-2024-0204 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PyOnlinePayReconService {

	/**
	 * 온라인납입 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyOnlinePayReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPyOnlinePayRecon(PyOnlinePayReconVO vo) throws Exception;

	/**
	 * 온라인납입 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyOnlinePayReconVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPyOnlinePayRecon(PyOnlinePayReconVO vo) throws Exception;

	/**
	 * 온라인납입 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyOnlinePayReconVO
	 * @return void형
	 * @exception Exception
	 */
	void removePyOnlinePayRecon(PyOnlinePayReconVO vo) throws Exception;

	/**
	 * 온라인납입 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyOnlinePayReconVO
	 * @return 조회한 온라인납입 대사
	 * @exception Exception
	 */
	PyOnlinePayReconVO retrievePyOnlinePayRecon(PyOnlinePayReconVO vo) throws Exception;

	/**
	 * 온라인납입 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인납입 대사 목록
	 * @exception Exception
	 */
	List<?> retrievePyOnlinePayReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 온라인납입 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인납입 대사 총 갯수
	 * @exception
	 */
	int retrievePyOnlinePayReconListCnt(CmmDefaultVO searchVO);

}
