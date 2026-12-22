package kr.co.nurilife.fis.fa.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FaAssetAprvService.java
 * @Description : 고정자산 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     김성훈         최초생성
 * @ 2014.04.22     권혁진         CSR-2014-0489 정렬순서 변경
 * @ 2015.05.06     황보람         CSR-2015-0868 개인정보 마스킹 적용
 * @ 2019.01.07     강민호         CSR-2019-0598 차세대 전환 대응
 * @ 2020.01.04     최동욱         CSR-2020-0372 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FaAssetAprvService {

	/**
	 * 고정자산 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaAssetAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertFaAssetAprv(FaAssetAprvVO vo) throws Exception;

	/**
	 * 고정자산 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaAssetAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void updateFaAssetAprv(FaAssetAprvVO vo) throws Exception;

	/**
	 * 고정자산 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaAssetAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteFaAssetAprv(FaAssetAprvVO vo) throws Exception;

	/**
	 * 고정자산 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetAprvVO
	 * @return 조회한 고정자산 결재
	 * @exception Exception
	 */
	FaAssetAprvVO selectFaAssetAprv(FaAssetAprvVO vo) throws Exception;

	/**
	 * 고정자산 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 결재 목록
	 * @exception Exception
	 */
	List<?> selectFaAssetAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고정자산 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 결재 총 갯수
	 * @exception
	 */
	int selectFaAssetAprvListTotCnt(CmmDefaultVO searchVO);

}
