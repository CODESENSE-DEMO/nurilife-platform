package kr.co.nurilife.fis.rs.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RsReserveHistService.java
 * @Description : 책임준비금 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.10     황보람         최초생성
 * @ 2014.05.01     조은비         CSR-2014-0864 페이징 오류 수정
 * @ 2017.09.04     최동욱         CSR-2017-0152 개인정보 마스킹 적용
 * @ 2021.05.09     강민호         CSR-2021-0548 불필요 로그 정리
 * @ 2023.01.12     장혜린         CSR-2023-0035 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RsReserveHistService {

	/**
	 * 책임준비금 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsReserveHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertRsReserveHist(RsReserveHistVO vo) throws Exception;

	/**
	 * 책임준비금 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsReserveHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateRsReserveHist(RsReserveHistVO vo) throws Exception;

	/**
	 * 책임준비금 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsReserveHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteRsReserveHist(RsReserveHistVO vo) throws Exception;

	/**
	 * 책임준비금 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsReserveHistVO
	 * @return 조회한 책임준비금 변경이력
	 * @exception Exception
	 */
	RsReserveHistVO selectRsReserveHist(RsReserveHistVO vo) throws Exception;

	/**
	 * 책임준비금 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectRsReserveHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 책임준비금 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 변경이력 총 갯수
	 * @exception
	 */
	int selectRsReserveHistListTotCnt(CmmDefaultVO searchVO);

}
