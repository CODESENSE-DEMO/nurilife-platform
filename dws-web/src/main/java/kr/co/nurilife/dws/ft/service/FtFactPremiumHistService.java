package kr.co.nurilife.dws.ft.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactPremiumHistService.java
 * @Description : 수입보험료팩트 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     박지영         최초생성
 * @ 2021.08.26     권혁진         CSR-2021-0122 화면 항목 변경
 * @ 2023.03.01     황보람         CSR-2023-0761 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FtFactPremiumHistService {

	/**
	 * 수입보험료팩트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactPremiumHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registFtFactPremiumHist(FtFactPremiumHistVO vo) throws Exception;

	/**
	 * 수입보험료팩트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactPremiumHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyFtFactPremiumHist(FtFactPremiumHistVO vo) throws Exception;

	/**
	 * 수입보험료팩트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactPremiumHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeFtFactPremiumHist(FtFactPremiumHistVO vo) throws Exception;

	/**
	 * 수입보험료팩트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactPremiumHistVO
	 * @return 조회한 수입보험료팩트 변경이력
	 * @exception Exception
	 */
	FtFactPremiumHistVO retrieveFtFactPremiumHist(FtFactPremiumHistVO vo) throws Exception;

	/**
	 * 수입보험료팩트 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수입보험료팩트 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveFtFactPremiumHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 수입보험료팩트 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수입보험료팩트 변경이력 총 갯수
	 * @exception
	 */
	int retrieveFtFactPremiumHistListCnt(CmmDefaultVO searchVO);

}
