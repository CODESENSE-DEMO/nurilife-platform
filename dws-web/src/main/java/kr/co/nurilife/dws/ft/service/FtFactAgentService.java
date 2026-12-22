package kr.co.nurilife.dws.ft.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactAgentService.java
 * @Description : 설계사실적팩트 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     최동욱         최초생성
 * @ 2018.04.07     권혁진         CSR-2018-0246 운영 오류 수정
 * @ 2023.06.14     최동욱         CSR-2023-0775 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FtFactAgentService {

	/**
	 * 설계사실적팩트을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactAgentVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registFtFactAgent(FtFactAgentVO vo) throws Exception;

	/**
	 * 설계사실적팩트을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactAgentVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyFtFactAgent(FtFactAgentVO vo) throws Exception;

	/**
	 * 설계사실적팩트을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactAgentVO
	 * @return void형
	 * @exception Exception
	 */
	void removeFtFactAgent(FtFactAgentVO vo) throws Exception;

	/**
	 * 설계사실적팩트을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactAgentVO
	 * @return 조회한 설계사실적팩트
	 * @exception Exception
	 */
	FtFactAgentVO retrieveFtFactAgent(FtFactAgentVO vo) throws Exception;

	/**
	 * 설계사실적팩트 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 설계사실적팩트 목록
	 * @exception Exception
	 */
	List<?> retrieveFtFactAgentList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 설계사실적팩트 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 설계사실적팩트 총 갯수
	 * @exception
	 */
	int retrieveFtFactAgentListCnt(CmmDefaultVO searchVO);

}
