package kr.co.nurilife.nbs.pa.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaPolicyReissueService.java
 * @Description : 증권재발행 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.18     권혁진         최초생성
 * @ 2018.05.10     오지은         CSR-2018-0653 정렬순서 변경
 * @ 2024.08.26     강민호         CSR-2024-0673 성능 개선(인덱스 힌트 추가)
 * @ 2024.09.28     윤태식         CSR-2024-0094 정렬순서 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2016.05.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PaPolicyReissueService {

	/**
	 * 증권재발행을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaPolicyReissueVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPaPolicyReissue(PaPolicyReissueVO vo) throws Exception;

	/**
	 * 증권재발행을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaPolicyReissueVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPaPolicyReissue(PaPolicyReissueVO vo) throws Exception;

	/**
	 * 증권재발행을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaPolicyReissueVO
	 * @return void형
	 * @exception Exception
	 */
	void removePaPolicyReissue(PaPolicyReissueVO vo) throws Exception;

	/**
	 * 증권재발행을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaPolicyReissueVO
	 * @return 조회한 증권재발행
	 * @exception Exception
	 */
	PaPolicyReissueVO retrievePaPolicyReissue(PaPolicyReissueVO vo) throws Exception;

	/**
	 * 증권재발행 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증권재발행 목록
	 * @exception Exception
	 */
	List<?> retrievePaPolicyReissueList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 증권재발행 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증권재발행 총 갯수
	 * @exception
	 */
	int retrievePaPolicyReissueListCnt(CmmDefaultVO searchVO);

}
