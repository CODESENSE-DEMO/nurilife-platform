package kr.co.nurilife.cpt.bd.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : BdBannerAprvService.java
 * @Description : 배너 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     김성훈         최초생성
 * @ 2022.08.21     박지영         CSR-2022-0214 운영 오류 수정
 * @ 2024.03.16     신미경         CSR-2024-0677 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface BdBannerAprvService {

	/**
	 * 배너 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdBannerAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registBdBannerAprv(BdBannerAprvVO vo) throws Exception;

	/**
	 * 배너 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdBannerAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyBdBannerAprv(BdBannerAprvVO vo) throws Exception;

	/**
	 * 배너 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdBannerAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void removeBdBannerAprv(BdBannerAprvVO vo) throws Exception;

	/**
	 * 배너 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdBannerAprvVO
	 * @return 조회한 배너 결재
	 * @exception Exception
	 */
	BdBannerAprvVO retrieveBdBannerAprv(BdBannerAprvVO vo) throws Exception;

	/**
	 * 배너 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배너 결재 목록
	 * @exception Exception
	 */
	List<?> retrieveBdBannerAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 배너 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배너 결재 총 갯수
	 * @exception
	 */
	int retrieveBdBannerAprvListCnt(CmmDefaultVO searchVO);

}
