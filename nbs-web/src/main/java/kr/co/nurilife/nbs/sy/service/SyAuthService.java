package kr.co.nurilife.nbs.sy.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : SyAuthService.java
 * @Description : 권한 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.16     정수진         최초생성
 * @ 2012.08.11     윤태식         CSR-2012-0606 상품 개정 반영
 * @ 2014.02.11     권혁진         CSR-2014-0652 운영 오류 수정
 * @ 2020.07.26     신미경         CSR-2020-0735 검색조건 기본값 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2011.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface SyAuthService {

	/**
	 * 권한을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SyAuthVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertSyAuth(SyAuthVO vo) throws Exception;

	/**
	 * 권한을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SyAuthVO
	 * @return void형
	 * @exception Exception
	 */
	void updateSyAuth(SyAuthVO vo) throws Exception;

	/**
	 * 권한을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SyAuthVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteSyAuth(SyAuthVO vo) throws Exception;

	/**
	 * 권한을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyAuthVO
	 * @return 조회한 권한
	 * @exception Exception
	 */
	SyAuthVO selectSyAuth(SyAuthVO vo) throws Exception;

	/**
	 * 권한 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 권한 목록
	 * @exception Exception
	 */
	List<?> selectSyAuthList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 권한 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 권한 총 갯수
	 * @exception
	 */
	int selectSyAuthListTotCnt(CmmDefaultVO searchVO);

}
