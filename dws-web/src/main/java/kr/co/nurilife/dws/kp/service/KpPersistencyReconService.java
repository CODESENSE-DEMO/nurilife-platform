package kr.co.nurilife.dws.kp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : KpPersistencyReconService.java
 * @Description : 유지율지표 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     박지영         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface KpPersistencyReconService {

	/**
	 * 유지율지표 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpPersistencyReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registKpPersistencyRecon(KpPersistencyReconVO vo) throws Exception;

	/**
	 * 유지율지표 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpPersistencyReconVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyKpPersistencyRecon(KpPersistencyReconVO vo) throws Exception;

	/**
	 * 유지율지표 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpPersistencyReconVO
	 * @return void형
	 * @exception Exception
	 */
	void removeKpPersistencyRecon(KpPersistencyReconVO vo) throws Exception;

	/**
	 * 유지율지표 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpPersistencyReconVO
	 * @return 조회한 유지율지표 대사
	 * @exception Exception
	 */
	KpPersistencyReconVO retrieveKpPersistencyRecon(KpPersistencyReconVO vo) throws Exception;

	/**
	 * 유지율지표 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 유지율지표 대사 목록
	 * @exception Exception
	 */
	List<?> retrieveKpPersistencyReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 유지율지표 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 유지율지표 대사 총 갯수
	 * @exception
	 */
	int retrieveKpPersistencyReconListCnt(CmmDefaultVO searchVO);

}
