package kr.co.nurilife.dws.dq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DqQualityResultAtchService.java
 * @Description : 품질점검결과 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     서준호         최초생성
 * @ 2018.04.21     이정민         CSR-2018-0338 검색조건 기본값 변경
 * @ 2023.06.24     정수진         CSR-2023-0178 개인정보 마스킹 적용
 * @ 2023.09.25     오지은         CSR-2023-0365 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DqQualityResultAtchService {

	/**
	 * 품질점검결과 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DqQualityResultAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDqQualityResultAtch(DqQualityResultAtchVO vo) throws Exception;

	/**
	 * 품질점검결과 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DqQualityResultAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDqQualityResultAtch(DqQualityResultAtchVO vo) throws Exception;

	/**
	 * 품질점검결과 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DqQualityResultAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDqQualityResultAtch(DqQualityResultAtchVO vo) throws Exception;

	/**
	 * 품질점검결과 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityResultAtchVO
	 * @return 조회한 품질점검결과 첨부
	 * @exception Exception
	 */
	DqQualityResultAtchVO retrieveDqQualityResultAtch(DqQualityResultAtchVO vo) throws Exception;

	/**
	 * 품질점검결과 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 첨부 목록
	 * @exception Exception
	 */
	List<?> retrieveDqQualityResultAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 품질점검결과 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 첨부 총 갯수
	 * @exception
	 */
	int retrieveDqQualityResultAtchListCnt(CmmDefaultVO searchVO);

}
