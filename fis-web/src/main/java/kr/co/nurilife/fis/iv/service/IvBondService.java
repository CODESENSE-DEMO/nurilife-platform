package kr.co.nurilife.fis.iv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : IvBondService.java
 * @Description : 채권투자 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.24     강민호         최초생성
 * @ 2013.04.13     김성훈         CSR-2013-0029 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface IvBondService {

	/**
	 * 채권투자을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvBondVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertIvBond(IvBondVO vo) throws Exception;

	/**
	 * 채권투자을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvBondVO
	 * @return void형
	 * @exception Exception
	 */
	void updateIvBond(IvBondVO vo) throws Exception;

	/**
	 * 채권투자을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvBondVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteIvBond(IvBondVO vo) throws Exception;

	/**
	 * 채권투자을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondVO
	 * @return 조회한 채권투자
	 * @exception Exception
	 */
	IvBondVO selectIvBond(IvBondVO vo) throws Exception;

	/**
	 * 채권투자 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 목록
	 * @exception Exception
	 */
	List<?> selectIvBondList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 채권투자 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 총 갯수
	 * @exception
	 */
	int selectIvBondListTotCnt(CmmDefaultVO searchVO);

}
