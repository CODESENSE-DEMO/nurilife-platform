package kr.co.nurilife.dws.dq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DqQualityResultHistService.java
 * @Description : 품질점검결과 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.12     황보람         최초생성
 * @ 2019.05.28     윤태식         CSR-2019-0043 권한 체크 추가
 * @ 2019.08.03     김성훈         CSR-2019-0768 금감원 지적사항 반영
 * @ 2020.01.04     오지은         CSR-2020-0142 신규 상품 대응
 * @ 2024.02.13     강민호         CSR-2024-0082 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DqQualityResultHistService {

	/**
	 * 품질점검결과 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DqQualityResultHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDqQualityResultHist(DqQualityResultHistVO vo) throws Exception;

	/**
	 * 품질점검결과 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DqQualityResultHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDqQualityResultHist(DqQualityResultHistVO vo) throws Exception;

	/**
	 * 품질점검결과 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DqQualityResultHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDqQualityResultHist(DqQualityResultHistVO vo) throws Exception;

	/**
	 * 품질점검결과 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityResultHistVO
	 * @return 조회한 품질점검결과 변경이력
	 * @exception Exception
	 */
	DqQualityResultHistVO retrieveDqQualityResultHist(DqQualityResultHistVO vo) throws Exception;

	/**
	 * 품질점검결과 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveDqQualityResultHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 품질점검결과 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 변경이력 총 갯수
	 * @exception
	 */
	int retrieveDqQualityResultHistListCnt(CmmDefaultVO searchVO);

}
