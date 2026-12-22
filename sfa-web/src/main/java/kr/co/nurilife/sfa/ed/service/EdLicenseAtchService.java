package kr.co.nurilife.sfa.ed.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : EdLicenseAtchService.java
 * @Description : 판매자격 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.19     윤태식         최초생성
 * @ 2017.12.09     김성훈         CSR-2017-0529 페이징 오류 수정
 * @ 2021.05.16     임재현         CSR-2021-0131 페이징 오류 수정
 * @ 2023.01.03     윤태식         CSR-2023-0790 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface EdLicenseAtchService {

	/**
	 * 판매자격 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdLicenseAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registEdLicenseAtch(EdLicenseAtchVO vo) throws Exception;

	/**
	 * 판매자격 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdLicenseAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyEdLicenseAtch(EdLicenseAtchVO vo) throws Exception;

	/**
	 * 판매자격 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdLicenseAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void removeEdLicenseAtch(EdLicenseAtchVO vo) throws Exception;

	/**
	 * 판매자격 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdLicenseAtchVO
	 * @return 조회한 판매자격 첨부
	 * @exception Exception
	 */
	EdLicenseAtchVO retrieveEdLicenseAtch(EdLicenseAtchVO vo) throws Exception;

	/**
	 * 판매자격 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매자격 첨부 목록
	 * @exception Exception
	 */
	List<?> retrieveEdLicenseAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 판매자격 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매자격 첨부 총 갯수
	 * @exception
	 */
	int retrieveEdLicenseAtchListCnt(CmmDefaultVO searchVO);

}
