package kr.co.nurilife.fis.rs.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RsReserveReconService.java
 * @Description : 책임준비금 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     이정민         최초생성
 * @ 2015.10.15     강민호         CSR-2015-0042 성능 개선(인덱스 힌트 추가)
 * @ 2015.11.15     신미경         CSR-2015-0110 화면 항목 변경
 * @ 2019.04.05     윤태식         CSR-2019-0654 불필요 로그 정리
 * @ 2023.03.25     장혜린         CSR-2023-0773 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RsReserveReconService {

	/**
	 * 책임준비금 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsReserveReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertRsReserveRecon(RsReserveReconVO vo) throws Exception;

	/**
	 * 책임준비금 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsReserveReconVO
	 * @return void형
	 * @exception Exception
	 */
	void updateRsReserveRecon(RsReserveReconVO vo) throws Exception;

	/**
	 * 책임준비금 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsReserveReconVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteRsReserveRecon(RsReserveReconVO vo) throws Exception;

	/**
	 * 책임준비금 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsReserveReconVO
	 * @return 조회한 책임준비금 대사
	 * @exception Exception
	 */
	RsReserveReconVO selectRsReserveRecon(RsReserveReconVO vo) throws Exception;

	/**
	 * 책임준비금 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 대사 목록
	 * @exception Exception
	 */
	List<?> selectRsReserveReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 책임준비금 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 대사 총 갯수
	 * @exception
	 */
	int selectRsReserveReconListTotCnt(CmmDefaultVO searchVO);

}
