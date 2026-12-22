package kr.co.nurilife.dws.gv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GvAccessGrantAprvService.java
 * @Description : 데이터권한 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.03     권혁진         최초생성
 * @ 2019.11.20     권혁진         CSR-2019-0408 정렬순서 변경
 * @ 2021.12.27     정수진         CSR-2021-0742 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GvAccessGrantAprvService {

	/**
	 * 데이터권한 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GvAccessGrantAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registGvAccessGrantAprv(GvAccessGrantAprvVO vo) throws Exception;

	/**
	 * 데이터권한 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GvAccessGrantAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyGvAccessGrantAprv(GvAccessGrantAprvVO vo) throws Exception;

	/**
	 * 데이터권한 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GvAccessGrantAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void removeGvAccessGrantAprv(GvAccessGrantAprvVO vo) throws Exception;

	/**
	 * 데이터권한 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvAccessGrantAprvVO
	 * @return 조회한 데이터권한 결재
	 * @exception Exception
	 */
	GvAccessGrantAprvVO retrieveGvAccessGrantAprv(GvAccessGrantAprvVO vo) throws Exception;

	/**
	 * 데이터권한 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 데이터권한 결재 목록
	 * @exception Exception
	 */
	List<?> retrieveGvAccessGrantAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 데이터권한 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 데이터권한 결재 총 갯수
	 * @exception
	 */
	int retrieveGvAccessGrantAprvListCnt(CmmDefaultVO searchVO);

}
