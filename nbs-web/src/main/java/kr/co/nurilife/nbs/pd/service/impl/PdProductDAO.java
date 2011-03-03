package kr.co.nurilife.nbs.pd.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pd.service.PdProductVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : PdProductDAO.java
 * @Description : 상품에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.14     조은비         최초생성
 * @ 2019.12.28     정수진         CSR-2019-0365 정렬순서 변경
 * @ 2021.09.19     박지영         CSR-2021-0638 성능 개선(인덱스 힌트 추가)
 * @ 2021.11.01     강민호         CSR-2021-0533 컬럼 추가에 따른 수정
 * @ 2024.08.02     황보람         CSR-2024-0702 조회조건 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (조은비)
 * @since 2011.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("pdProductDAO")
public class PdProductDAO extends EgovAbstractMapper {

	/**
	 * 상품을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PdProductVO
	 * @exception Exception
	 */
	public void insertPdProduct(PdProductVO vo) throws Exception {
		insert("pdProductDAO.insertPdProduct", vo);
	}

	/**
	 * 상품을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PdProductVO
	 * @exception Exception
	 */
	public void updatePdProduct(PdProductVO vo) throws Exception {
		update("pdProductDAO.updatePdProduct", vo);
	}

	/**
	 * 상품을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PdProductVO
	 * @exception Exception
	 */
	public void deletePdProduct(PdProductVO vo) throws Exception {
		delete("pdProductDAO.deletePdProduct", vo);
	}

	/**
	 * 상품을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdProductVO
	 * @return 조회한 상품
	 * @exception Exception
	 */
	public PdProductVO selectPdProduct(PdProductVO vo) throws Exception {
		return (PdProductVO) selectOne("pdProductDAO.selectPdProduct", vo);
	}

	/**
	 * 상품 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품 목록
	 * @exception Exception
	 */
	public List<?> selectPdProductList(CmmDefaultVO searchVO) throws Exception {
		return selectList("pdProductDAO.selectPdProductList", searchVO);
	}

	/**
	 * 상품 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품 총 갯수
	 * @exception
	 */
	public int selectPdProductListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("pdProductDAO.selectPdProductListTotCnt", searchVO);
	}

}
