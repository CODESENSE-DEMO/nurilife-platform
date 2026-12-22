package kr.co.nurilife.cpt.bd.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : BdBannerAtchService.java
 * @Description : 배너 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.26     임재현         최초생성
 * @ 2021.02.14     김성훈         CSR-2021-0572 검색조건 기본값 변경
 * @ 2023.09.15     정수진         CSR-2023-0828 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface BdBannerAtchService {

	/**
	 * 배너 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdBannerAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registBdBannerAtch(BdBannerAtchVO vo) throws Exception;

	/**
	 * 배너 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdBannerAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyBdBannerAtch(BdBannerAtchVO vo) throws Exception;

	/**
	 * 배너 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdBannerAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void removeBdBannerAtch(BdBannerAtchVO vo) throws Exception;

	/**
	 * 배너 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdBannerAtchVO
	 * @return 조회한 배너 첨부
	 * @exception Exception
	 */
	BdBannerAtchVO retrieveBdBannerAtch(BdBannerAtchVO vo) throws Exception;

	/**
	 * 배너 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배너 첨부 목록
	 * @exception Exception
	 */
	List<?> retrieveBdBannerAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 배너 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배너 첨부 총 갯수
	 * @exception
	 */
	int retrieveBdBannerAtchListCnt(CmmDefaultVO searchVO);

}
