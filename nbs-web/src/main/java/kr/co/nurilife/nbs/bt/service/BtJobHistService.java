package kr.co.nurilife.nbs.bt.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : BtJobHistService.java
 * @Description : 배치이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.27     조은비         최초생성
 * @ 2017.04.22     임재현         CSR-2017-0192 페이징 오류 수정
 * @ 2019.06.05     박지영         CSR-2019-0460 예외처리 보완
 * @ 2019.07.28     황보람         CSR-2019-0084 예외처리 보완
 *
 * @author 누리생명 신계약시스템 구축 TF (조은비)
 * @since 2016.05.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface BtJobHistService {

	/**
	 * 배치이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BtJobHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registBtJobHist(BtJobHistVO vo) throws Exception;

	/**
	 * 배치이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BtJobHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyBtJobHist(BtJobHistVO vo) throws Exception;

	/**
	 * 배치이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BtJobHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeBtJobHist(BtJobHistVO vo) throws Exception;

	/**
	 * 배치이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BtJobHistVO
	 * @return 조회한 배치이력
	 * @exception Exception
	 */
	BtJobHistVO retrieveBtJobHist(BtJobHistVO vo) throws Exception;

	/**
	 * 배치이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배치이력 목록
	 * @exception Exception
	 */
	List<?> retrieveBtJobHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 배치이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배치이력 총 갯수
	 * @exception
	 */
	int retrieveBtJobHistListCnt(CmmDefaultVO searchVO);

}
