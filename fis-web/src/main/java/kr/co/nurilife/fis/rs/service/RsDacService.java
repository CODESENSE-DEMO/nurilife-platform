package kr.co.nurilife.fis.rs.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RsDacService.java
 * @Description : 이연신계약비 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     한승우         최초생성
 * @ 2021.10.08     이정민         CSR-2021-0109 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RsDacService {

	/**
	 * 이연신계약비을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsDacVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertRsDac(RsDacVO vo) throws Exception;

	/**
	 * 이연신계약비을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsDacVO
	 * @return void형
	 * @exception Exception
	 */
	void updateRsDac(RsDacVO vo) throws Exception;

	/**
	 * 이연신계약비을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsDacVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteRsDac(RsDacVO vo) throws Exception;

	/**
	 * 이연신계약비을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacVO
	 * @return 조회한 이연신계약비
	 * @exception Exception
	 */
	RsDacVO selectRsDac(RsDacVO vo) throws Exception;

	/**
	 * 이연신계약비 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 목록
	 * @exception Exception
	 */
	List<?> selectRsDacList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 이연신계약비 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 총 갯수
	 * @exception
	 */
	int selectRsDacListTotCnt(CmmDefaultVO searchVO);

}
