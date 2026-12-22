package kr.co.nurilife.dws.ft.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactAgentCrctService.java
 * @Description : 설계사실적팩트 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     임재현         최초생성
 * @ 2021.08.11     정수진         CSR-2021-0222 신규 상품 대응
 * @ 2022.10.04     윤태식         CSR-2022-0118 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FtFactAgentCrctService {

	/**
	 * 설계사실적팩트 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactAgentCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registFtFactAgentCrct(FtFactAgentCrctVO vo) throws Exception;

	/**
	 * 설계사실적팩트 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactAgentCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyFtFactAgentCrct(FtFactAgentCrctVO vo) throws Exception;

	/**
	 * 설계사실적팩트 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactAgentCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void removeFtFactAgentCrct(FtFactAgentCrctVO vo) throws Exception;

	/**
	 * 설계사실적팩트 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactAgentCrctVO
	 * @return 조회한 설계사실적팩트 정정
	 * @exception Exception
	 */
	FtFactAgentCrctVO retrieveFtFactAgentCrct(FtFactAgentCrctVO vo) throws Exception;

	/**
	 * 설계사실적팩트 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 설계사실적팩트 정정 목록
	 * @exception Exception
	 */
	List<?> retrieveFtFactAgentCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 설계사실적팩트 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 설계사실적팩트 정정 총 갯수
	 * @exception
	 */
	int retrieveFtFactAgentCrctListCnt(CmmDefaultVO searchVO);

}
