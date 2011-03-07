package kr.co.nurilife.nbs.cs.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : CsCustAddrService.java
 * @Description : 고객주소 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.14     박지영         최초생성
 * @ 2012.07.23     정수진         CSR-2012-0453 컬럼 추가에 따른 수정
 * @ 2018.06.12     조은비         CSR-2018-0163 화면 항목 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2011.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CsCustAddrService {

	/**
	 * 고객주소을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CsCustAddrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCsCustAddr(CsCustAddrVO vo) throws Exception;

	/**
	 * 고객주소을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CsCustAddrVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCsCustAddr(CsCustAddrVO vo) throws Exception;

	/**
	 * 고객주소을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CsCustAddrVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCsCustAddr(CsCustAddrVO vo) throws Exception;

	/**
	 * 고객주소을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustAddrVO
	 * @return 조회한 고객주소
	 * @exception Exception
	 */
	CsCustAddrVO selectCsCustAddr(CsCustAddrVO vo) throws Exception;

	/**
	 * 고객주소 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객주소 목록
	 * @exception Exception
	 */
	List<?> selectCsCustAddrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객주소 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객주소 총 갯수
	 * @exception
	 */
	int selectCsCustAddrListTotCnt(CmmDefaultVO searchVO);

}
