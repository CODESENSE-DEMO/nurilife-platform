package kr.co.nurilife.dws.kp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : KpRiskIndexNotiService.java
 * @Description : 리스크지표 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     한승우         최초생성
 * @ 2018.05.10     김성훈         CSR-2018-0803 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface KpRiskIndexNotiService {

	/**
	 * 리스크지표 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpRiskIndexNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registKpRiskIndexNoti(KpRiskIndexNotiVO vo) throws Exception;

	/**
	 * 리스크지표 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpRiskIndexNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyKpRiskIndexNoti(KpRiskIndexNotiVO vo) throws Exception;

	/**
	 * 리스크지표 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpRiskIndexNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removeKpRiskIndexNoti(KpRiskIndexNotiVO vo) throws Exception;

	/**
	 * 리스크지표 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpRiskIndexNotiVO
	 * @return 조회한 리스크지표 통지
	 * @exception Exception
	 */
	KpRiskIndexNotiVO retrieveKpRiskIndexNoti(KpRiskIndexNotiVO vo) throws Exception;

	/**
	 * 리스크지표 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 통지 목록
	 * @exception Exception
	 */
	List<?> retrieveKpRiskIndexNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 리스크지표 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 통지 총 갯수
	 * @exception
	 */
	int retrieveKpRiskIndexNotiListCnt(CmmDefaultVO searchVO);

}
