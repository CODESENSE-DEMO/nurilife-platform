package kr.co.nurilife.ccs.ct.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtScriptHistService.java
 * @Description : 상담스크립트 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.26     최동욱         최초생성
 * @ 2015.04.11     최동욱         CSR-2015-0215 조회조건 추가
 * @ 2015.06.26     최동욱         CSR-2015-0642 성능 개선(인덱스 힌트 추가)
 * @ 2019.10.12     황보람         CSR-2019-0071 검색조건 기본값 변경
 * @ 2020.04.15     윤태식         CSR-2020-0464 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CtScriptHistService {

	/**
	 * 상담스크립트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtScriptHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCtScriptHist(CtScriptHistVO vo) throws Exception;

	/**
	 * 상담스크립트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtScriptHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCtScriptHist(CtScriptHistVO vo) throws Exception;

	/**
	 * 상담스크립트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtScriptHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCtScriptHist(CtScriptHistVO vo) throws Exception;

	/**
	 * 상담스크립트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtScriptHistVO
	 * @return 조회한 상담스크립트 변경이력
	 * @exception Exception
	 */
	CtScriptHistVO selectCtScriptHist(CtScriptHistVO vo) throws Exception;

	/**
	 * 상담스크립트 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectCtScriptHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상담스크립트 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 변경이력 총 갯수
	 * @exception
	 */
	int selectCtScriptHistListTotCnt(CmmDefaultVO searchVO);

}
