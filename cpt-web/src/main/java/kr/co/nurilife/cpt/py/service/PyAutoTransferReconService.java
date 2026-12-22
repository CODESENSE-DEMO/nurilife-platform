package kr.co.nurilife.cpt.py.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PyAutoTransferReconService.java
 * @Description : 자동이체신청 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     최동욱         최초생성
 * @ 2022.07.03     최동욱         CSR-2022-0816 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PyAutoTransferReconService {

	/**
	 * 자동이체신청 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyAutoTransferReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPyAutoTransferRecon(PyAutoTransferReconVO vo) throws Exception;

	/**
	 * 자동이체신청 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyAutoTransferReconVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPyAutoTransferRecon(PyAutoTransferReconVO vo) throws Exception;

	/**
	 * 자동이체신청 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyAutoTransferReconVO
	 * @return void형
	 * @exception Exception
	 */
	void removePyAutoTransferRecon(PyAutoTransferReconVO vo) throws Exception;

	/**
	 * 자동이체신청 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyAutoTransferReconVO
	 * @return 조회한 자동이체신청 대사
	 * @exception Exception
	 */
	PyAutoTransferReconVO retrievePyAutoTransferRecon(PyAutoTransferReconVO vo) throws Exception;

	/**
	 * 자동이체신청 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체신청 대사 목록
	 * @exception Exception
	 */
	List<?> retrievePyAutoTransferReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 자동이체신청 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체신청 대사 총 갯수
	 * @exception
	 */
	int retrievePyAutoTransferReconListCnt(CmmDefaultVO searchVO);

}
