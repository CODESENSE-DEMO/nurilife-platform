package kr.co.nurilife.sfa.pf.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfAwardHistService.java
 * @Description : 시상 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     신미경         최초생성
 * @ 2020.01.13     권혁진         CSR-2020-0216 정렬순서 변경
 * @ 2022.10.02     강민호         CSR-2022-0477 검색조건 기본값 변경
 * @ 2024.07.03     임재현         CSR-2024-0650 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PfAwardHistService {

	/**
	 * 시상 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfAwardHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPfAwardHist(PfAwardHistVO vo) throws Exception;

	/**
	 * 시상 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfAwardHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPfAwardHist(PfAwardHistVO vo) throws Exception;

	/**
	 * 시상 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfAwardHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removePfAwardHist(PfAwardHistVO vo) throws Exception;

	/**
	 * 시상 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfAwardHistVO
	 * @return 조회한 시상 변경이력
	 * @exception Exception
	 */
	PfAwardHistVO retrievePfAwardHist(PfAwardHistVO vo) throws Exception;

	/**
	 * 시상 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시상 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrievePfAwardHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 시상 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시상 변경이력 총 갯수
	 * @exception
	 */
	int retrievePfAwardHistListCnt(CmmDefaultVO searchVO);

}
