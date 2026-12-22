package kr.co.nurilife.dws.st.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : StChangeLogReconService.java
 * @Description : 변경분수집 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.25     김성훈         최초생성
 * @ 2018.01.25     권혁진         CSR-2018-0501 권한 체크 추가
 * @ 2021.06.14     정수진         CSR-2021-0489 성능 개선(인덱스 힌트 추가)
 * @ 2023.03.27     장혜린         CSR-2023-0857 성능 개선(인덱스 힌트 추가)
 * @ 2024.09.17     권혁진         CSR-2024-0402 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface StChangeLogReconService {

	/**
	 * 변경분수집 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StChangeLogReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registStChangeLogRecon(StChangeLogReconVO vo) throws Exception;

	/**
	 * 변경분수집 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StChangeLogReconVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyStChangeLogRecon(StChangeLogReconVO vo) throws Exception;

	/**
	 * 변경분수집 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StChangeLogReconVO
	 * @return void형
	 * @exception Exception
	 */
	void removeStChangeLogRecon(StChangeLogReconVO vo) throws Exception;

	/**
	 * 변경분수집 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StChangeLogReconVO
	 * @return 조회한 변경분수집 대사
	 * @exception Exception
	 */
	StChangeLogReconVO retrieveStChangeLogRecon(StChangeLogReconVO vo) throws Exception;

	/**
	 * 변경분수집 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 변경분수집 대사 목록
	 * @exception Exception
	 */
	List<?> retrieveStChangeLogReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 변경분수집 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 변경분수집 대사 총 갯수
	 * @exception
	 */
	int retrieveStChangeLogReconListCnt(CmmDefaultVO searchVO);

}
