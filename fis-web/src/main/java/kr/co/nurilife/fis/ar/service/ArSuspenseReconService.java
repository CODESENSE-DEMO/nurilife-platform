package kr.co.nurilife.fis.ar.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ArSuspenseReconService.java
 * @Description : 가수금 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     정수진         최초생성
 * @ 2013.06.11     권혁진         CSR-2013-0551 컬럼 추가에 따른 수정
 * @ 2019.03.22     한승우         CSR-2019-0422 페이징 오류 수정
 * @ 2024.12.27     최동욱         CSR-2024-0544 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ArSuspenseReconService {

	/**
	 * 가수금 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArSuspenseReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertArSuspenseRecon(ArSuspenseReconVO vo) throws Exception;

	/**
	 * 가수금 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArSuspenseReconVO
	 * @return void형
	 * @exception Exception
	 */
	void updateArSuspenseRecon(ArSuspenseReconVO vo) throws Exception;

	/**
	 * 가수금 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArSuspenseReconVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteArSuspenseRecon(ArSuspenseReconVO vo) throws Exception;

	/**
	 * 가수금 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArSuspenseReconVO
	 * @return 조회한 가수금 대사
	 * @exception Exception
	 */
	ArSuspenseReconVO selectArSuspenseRecon(ArSuspenseReconVO vo) throws Exception;

	/**
	 * 가수금 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 대사 목록
	 * @exception Exception
	 */
	List<?> selectArSuspenseReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 가수금 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 대사 총 갯수
	 * @exception
	 */
	int selectArSuspenseReconListTotCnt(CmmDefaultVO searchVO);

}
