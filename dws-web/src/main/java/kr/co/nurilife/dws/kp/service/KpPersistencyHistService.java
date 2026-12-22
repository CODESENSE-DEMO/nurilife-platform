package kr.co.nurilife.dws.kp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : KpPersistencyHistService.java
 * @Description : 유지율지표 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.02     임재현         최초생성
 * @ 2019.01.07     신미경         CSR-2019-0871 차세대 전환 대응
 * @ 2024.11.21     신미경         CSR-2024-0515 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface KpPersistencyHistService {

	/**
	 * 유지율지표 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpPersistencyHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registKpPersistencyHist(KpPersistencyHistVO vo) throws Exception;

	/**
	 * 유지율지표 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpPersistencyHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyKpPersistencyHist(KpPersistencyHistVO vo) throws Exception;

	/**
	 * 유지율지표 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpPersistencyHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeKpPersistencyHist(KpPersistencyHistVO vo) throws Exception;

	/**
	 * 유지율지표 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpPersistencyHistVO
	 * @return 조회한 유지율지표 변경이력
	 * @exception Exception
	 */
	KpPersistencyHistVO retrieveKpPersistencyHist(KpPersistencyHistVO vo) throws Exception;

	/**
	 * 유지율지표 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 유지율지표 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveKpPersistencyHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 유지율지표 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 유지율지표 변경이력 총 갯수
	 * @exception
	 */
	int retrieveKpPersistencyHistListCnt(CmmDefaultVO searchVO);

}
