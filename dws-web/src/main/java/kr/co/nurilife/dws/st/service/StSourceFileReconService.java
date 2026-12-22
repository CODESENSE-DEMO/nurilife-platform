package kr.co.nurilife.dws.st.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : StSourceFileReconService.java
 * @Description : 원천파일 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.09     정수진         최초생성
 * @ 2019.06.01     한승우         CSR-2019-0162 정렬순서 변경
 * @ 2021.01.14     장혜린         CSR-2021-0242 조회조건 추가
 * @ 2024.09.14     이정민         CSR-2024-0735 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface StSourceFileReconService {

	/**
	 * 원천파일 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StSourceFileReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registStSourceFileRecon(StSourceFileReconVO vo) throws Exception;

	/**
	 * 원천파일 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StSourceFileReconVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyStSourceFileRecon(StSourceFileReconVO vo) throws Exception;

	/**
	 * 원천파일 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StSourceFileReconVO
	 * @return void형
	 * @exception Exception
	 */
	void removeStSourceFileRecon(StSourceFileReconVO vo) throws Exception;

	/**
	 * 원천파일 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StSourceFileReconVO
	 * @return 조회한 원천파일 대사
	 * @exception Exception
	 */
	StSourceFileReconVO retrieveStSourceFileRecon(StSourceFileReconVO vo) throws Exception;

	/**
	 * 원천파일 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 대사 목록
	 * @exception Exception
	 */
	List<?> retrieveStSourceFileReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 원천파일 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 대사 총 갯수
	 * @exception
	 */
	int retrieveStSourceFileReconListCnt(CmmDefaultVO searchVO);

}
