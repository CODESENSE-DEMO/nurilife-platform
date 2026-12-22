package kr.co.nurilife.dws.st.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : StSourceFileAtchService.java
 * @Description : 원천파일 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     김성훈         최초생성
 * @ 2019.01.27     조은비         CSR-2019-0265 성능 개선(인덱스 힌트 추가)
 * @ 2019.09.04     이정민         CSR-2019-0451 운영 오류 수정
 * @ 2020.07.19     황보람         CSR-2020-0768 컬럼 추가에 따른 수정
 * @ 2023.03.28     박지영         CSR-2023-0622 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface StSourceFileAtchService {

	/**
	 * 원천파일 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StSourceFileAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registStSourceFileAtch(StSourceFileAtchVO vo) throws Exception;

	/**
	 * 원천파일 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StSourceFileAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyStSourceFileAtch(StSourceFileAtchVO vo) throws Exception;

	/**
	 * 원천파일 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StSourceFileAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void removeStSourceFileAtch(StSourceFileAtchVO vo) throws Exception;

	/**
	 * 원천파일 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StSourceFileAtchVO
	 * @return 조회한 원천파일 첨부
	 * @exception Exception
	 */
	StSourceFileAtchVO retrieveStSourceFileAtch(StSourceFileAtchVO vo) throws Exception;

	/**
	 * 원천파일 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 첨부 목록
	 * @exception Exception
	 */
	List<?> retrieveStSourceFileAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 원천파일 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 첨부 총 갯수
	 * @exception
	 */
	int retrieveStSourceFileAtchListCnt(CmmDefaultVO searchVO);

}
