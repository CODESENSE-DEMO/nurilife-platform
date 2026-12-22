package kr.co.nurilife.dws.ft.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactAgentHistService.java
 * @Description : 설계사실적팩트 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     권혁진         최초생성
 * @ 2018.06.20     김성훈         CSR-2018-0197 검색조건 기본값 변경
 * @ 2021.03.24     김성훈         CSR-2021-0809 불필요 로그 정리
 * @ 2023.12.10     김성훈         CSR-2023-0285 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FtFactAgentHistService {

	/**
	 * 설계사실적팩트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactAgentHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registFtFactAgentHist(FtFactAgentHistVO vo) throws Exception;

	/**
	 * 설계사실적팩트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactAgentHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyFtFactAgentHist(FtFactAgentHistVO vo) throws Exception;

	/**
	 * 설계사실적팩트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactAgentHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeFtFactAgentHist(FtFactAgentHistVO vo) throws Exception;

	/**
	 * 설계사실적팩트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactAgentHistVO
	 * @return 조회한 설계사실적팩트 변경이력
	 * @exception Exception
	 */
	FtFactAgentHistVO retrieveFtFactAgentHist(FtFactAgentHistVO vo) throws Exception;

	/**
	 * 설계사실적팩트 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 설계사실적팩트 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveFtFactAgentHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 설계사실적팩트 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 설계사실적팩트 변경이력 총 갯수
	 * @exception
	 */
	int retrieveFtFactAgentHistListCnt(CmmDefaultVO searchVO);

}
