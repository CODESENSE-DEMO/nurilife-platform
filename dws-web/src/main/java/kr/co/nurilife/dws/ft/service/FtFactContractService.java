package kr.co.nurilife.dws.ft.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactContractService.java
 * @Description : 계약팩트 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.03     임재현         최초생성
 * @ 2020.08.19     윤태식         CSR-2020-0625 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FtFactContractService {

	/**
	 * 계약팩트을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactContractVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registFtFactContract(FtFactContractVO vo) throws Exception;

	/**
	 * 계약팩트을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactContractVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyFtFactContract(FtFactContractVO vo) throws Exception;

	/**
	 * 계약팩트을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactContractVO
	 * @return void형
	 * @exception Exception
	 */
	void removeFtFactContract(FtFactContractVO vo) throws Exception;

	/**
	 * 계약팩트을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactContractVO
	 * @return 조회한 계약팩트
	 * @exception Exception
	 */
	FtFactContractVO retrieveFtFactContract(FtFactContractVO vo) throws Exception;

	/**
	 * 계약팩트 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 목록
	 * @exception Exception
	 */
	List<?> retrieveFtFactContractList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계약팩트 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 총 갯수
	 * @exception
	 */
	int retrieveFtFactContractListCnt(CmmDefaultVO searchVO);

}
