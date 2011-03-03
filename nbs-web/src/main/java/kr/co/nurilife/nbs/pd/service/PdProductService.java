package kr.co.nurilife.nbs.pd.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PdProductService.java
 * @Description : 상품 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.12     정수진         최초생성
 * @ 2018.11.03     서준호         CSR-2018-0730 정렬순서 변경
 * @ 2019.11.15     최동욱         CSR-2019-0470 권한 체크 추가
 * @ 2023.11.21     박지영         CSR-2023-0609 운영 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2011.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PdProductService {

	/**
	 * 상품을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PdProductVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertPdProduct(PdProductVO vo) throws Exception;

	/**
	 * 상품을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PdProductVO
	 * @return void형
	 * @exception Exception
	 */
	void updatePdProduct(PdProductVO vo) throws Exception;

	/**
	 * 상품을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PdProductVO
	 * @return void형
	 * @exception Exception
	 */
	void deletePdProduct(PdProductVO vo) throws Exception;

	/**
	 * 상품을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdProductVO
	 * @return 조회한 상품
	 * @exception Exception
	 */
	PdProductVO selectPdProduct(PdProductVO vo) throws Exception;

	/**
	 * 상품 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품 목록
	 * @exception Exception
	 */
	List<?> selectPdProductList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상품 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품 총 갯수
	 * @exception
	 */
	int selectPdProductListTotCnt(CmmDefaultVO searchVO);

}
