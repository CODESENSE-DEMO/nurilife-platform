package kr.co.nurilife.sfa.pf.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfAwardAprvService.java
 * @Description : 시상 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     정수진         최초생성
 * @ 2020.01.13     임재현         CSR-2020-0560 개인정보 마스킹 적용
 * @ 2022.10.26     윤태식         CSR-2022-0849 불필요 로그 정리
 * @ 2022.12.23     최동욱         CSR-2022-0705 조회조건 추가
 * @ 2024.09.23     서준호         CSR-2024-0709 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PfAwardAprvService {

	/**
	 * 시상 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfAwardAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPfAwardAprv(PfAwardAprvVO vo) throws Exception;

	/**
	 * 시상 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfAwardAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPfAwardAprv(PfAwardAprvVO vo) throws Exception;

	/**
	 * 시상 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfAwardAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void removePfAwardAprv(PfAwardAprvVO vo) throws Exception;

	/**
	 * 시상 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfAwardAprvVO
	 * @return 조회한 시상 결재
	 * @exception Exception
	 */
	PfAwardAprvVO retrievePfAwardAprv(PfAwardAprvVO vo) throws Exception;

	/**
	 * 시상 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시상 결재 목록
	 * @exception Exception
	 */
	List<?> retrievePfAwardAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 시상 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시상 결재 총 갯수
	 * @exception
	 */
	int retrievePfAwardAprvListCnt(CmmDefaultVO searchVO);

}
