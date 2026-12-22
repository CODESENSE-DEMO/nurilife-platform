package kr.co.nurilife.fis.rs.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RsReserveService.java
 * @Description : 책임준비금 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     권혁진         최초생성
 * @ 2015.10.15     장혜린         CSR-2015-0734 페이징 오류 수정
 * @ 2017.04.19     최동욱         CSR-2017-0811 금감원 지적사항 반영
 * @ 2020.09.06     오지은         CSR-2020-0300 컬럼 추가에 따른 수정
 * @ 2021.10.22     권혁진         CSR-2021-0286 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RsReserveService {

	/**
	 * 책임준비금을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsReserveVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertRsReserve(RsReserveVO vo) throws Exception;

	/**
	 * 책임준비금을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsReserveVO
	 * @return void형
	 * @exception Exception
	 */
	void updateRsReserve(RsReserveVO vo) throws Exception;

	/**
	 * 책임준비금을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsReserveVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteRsReserve(RsReserveVO vo) throws Exception;

	/**
	 * 책임준비금을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsReserveVO
	 * @return 조회한 책임준비금
	 * @exception Exception
	 */
	RsReserveVO selectRsReserve(RsReserveVO vo) throws Exception;

	/**
	 * 책임준비금 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 목록
	 * @exception Exception
	 */
	List<?> selectRsReserveList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 책임준비금 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 총 갯수
	 * @exception
	 */
	int selectRsReserveListTotCnt(CmmDefaultVO searchVO);

}
