package kr.co.nurilife.dws.dq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DqQualityResultService.java
 * @Description : 품질점검결과 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     윤태식         최초생성
 * @ 2021.03.23     박지영         CSR-2021-0342 권한 체크 추가
 * @ 2021.11.13     한승우         CSR-2021-0414 예외처리 보완
 * @ 2022.03.19     황보람         CSR-2022-0798 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DqQualityResultService {

	/**
	 * 품질점검결과을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DqQualityResultVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDqQualityResult(DqQualityResultVO vo) throws Exception;

	/**
	 * 품질점검결과을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DqQualityResultVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDqQualityResult(DqQualityResultVO vo) throws Exception;

	/**
	 * 품질점검결과을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DqQualityResultVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDqQualityResult(DqQualityResultVO vo) throws Exception;

	/**
	 * 품질점검결과을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityResultVO
	 * @return 조회한 품질점검결과
	 * @exception Exception
	 */
	DqQualityResultVO retrieveDqQualityResult(DqQualityResultVO vo) throws Exception;

	/**
	 * 품질점검결과 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 목록
	 * @exception Exception
	 */
	List<?> retrieveDqQualityResultList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 품질점검결과 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 총 갯수
	 * @exception
	 */
	int retrieveDqQualityResultListCnt(CmmDefaultVO searchVO);

}
