package kr.co.nurilife.sfa.ed.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : EdLicenseTrgtService.java
 * @Description : 판매자격 처리대상 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     신미경         최초생성
 * @ 2016.04.13     신미경         CSR-2016-0628 검색조건 기본값 변경
 * @ 2016.12.22     윤태식         CSR-2016-0185 컬럼 추가에 따른 수정
 * @ 2019.05.15     윤태식         CSR-2019-0871 검색조건 기본값 변경
 * @ 2021.05.02     이정민         CSR-2021-0771 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface EdLicenseTrgtService {

	/**
	 * 판매자격 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdLicenseTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registEdLicenseTrgt(EdLicenseTrgtVO vo) throws Exception;

	/**
	 * 판매자격 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdLicenseTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyEdLicenseTrgt(EdLicenseTrgtVO vo) throws Exception;

	/**
	 * 판매자격 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdLicenseTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void removeEdLicenseTrgt(EdLicenseTrgtVO vo) throws Exception;

	/**
	 * 판매자격 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdLicenseTrgtVO
	 * @return 조회한 판매자격 처리대상
	 * @exception Exception
	 */
	EdLicenseTrgtVO retrieveEdLicenseTrgt(EdLicenseTrgtVO vo) throws Exception;

	/**
	 * 판매자격 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매자격 처리대상 목록
	 * @exception Exception
	 */
	List<?> retrieveEdLicenseTrgtList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 판매자격 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매자격 처리대상 총 갯수
	 * @exception
	 */
	int retrieveEdLicenseTrgtListCnt(CmmDefaultVO searchVO);

}
