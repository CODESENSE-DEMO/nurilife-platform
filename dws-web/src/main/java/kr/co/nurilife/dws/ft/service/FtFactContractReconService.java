package kr.co.nurilife.dws.ft.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactContractReconService.java
 * @Description : 계약팩트 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     장혜린         최초생성
 * @ 2020.12.06     황보람         CSR-2020-0188 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FtFactContractReconService {

	/**
	 * 계약팩트 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactContractReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registFtFactContractRecon(FtFactContractReconVO vo) throws Exception;

	/**
	 * 계약팩트 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactContractReconVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyFtFactContractRecon(FtFactContractReconVO vo) throws Exception;

	/**
	 * 계약팩트 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactContractReconVO
	 * @return void형
	 * @exception Exception
	 */
	void removeFtFactContractRecon(FtFactContractReconVO vo) throws Exception;

	/**
	 * 계약팩트 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactContractReconVO
	 * @return 조회한 계약팩트 대사
	 * @exception Exception
	 */
	FtFactContractReconVO retrieveFtFactContractRecon(FtFactContractReconVO vo) throws Exception;

	/**
	 * 계약팩트 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 대사 목록
	 * @exception Exception
	 */
	List<?> retrieveFtFactContractReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계약팩트 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 대사 총 갯수
	 * @exception
	 */
	int retrieveFtFactContractReconListCnt(CmmDefaultVO searchVO);

}
