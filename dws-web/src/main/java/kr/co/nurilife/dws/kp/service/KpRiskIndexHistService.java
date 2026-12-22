package kr.co.nurilife.dws.kp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : KpRiskIndexHistService.java
 * @Description : 리스크지표 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.04     서준호         최초생성
 * @ 2019.01.04     임재현         CSR-2019-0733 운영 오류 수정
 * @ 2019.02.18     최동욱         CSR-2019-0207 개인정보 마스킹 적용
 * @ 2020.04.05     김성훈         CSR-2020-0238 차세대 전환 대응
 * @ 2021.01.20     임재현         CSR-2021-0831 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface KpRiskIndexHistService {

	/**
	 * 리스크지표 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpRiskIndexHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registKpRiskIndexHist(KpRiskIndexHistVO vo) throws Exception;

	/**
	 * 리스크지표 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpRiskIndexHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyKpRiskIndexHist(KpRiskIndexHistVO vo) throws Exception;

	/**
	 * 리스크지표 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpRiskIndexHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeKpRiskIndexHist(KpRiskIndexHistVO vo) throws Exception;

	/**
	 * 리스크지표 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpRiskIndexHistVO
	 * @return 조회한 리스크지표 변경이력
	 * @exception Exception
	 */
	KpRiskIndexHistVO retrieveKpRiskIndexHist(KpRiskIndexHistVO vo) throws Exception;

	/**
	 * 리스크지표 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveKpRiskIndexHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 리스크지표 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 변경이력 총 갯수
	 * @exception
	 */
	int retrieveKpRiskIndexHistListCnt(CmmDefaultVO searchVO);

}
