package kr.co.nurilife.nbs.pd.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pd.service.PdProdRiderVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : PdProdRiderDAO.java
 * @Description : 상품특약매핑에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.18     이정민         최초생성
 * @ 2012.02.18     임재현         CSR-2012-0384 정렬순서 변경
 * @ 2014.08.17     이정민         CSR-2014-0136 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (이정민)
 * @since 2011.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("pdProdRiderDAO")
public class PdProdRiderDAO extends EgovAbstractMapper {

	/**
	 * 상품특약매핑을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PdProdRiderVO
	 * @exception Exception
	 */
	public void insertPdProdRider(PdProdRiderVO vo) throws Exception {
		insert("pdProdRiderDAO.insertPdProdRider", vo);
	}

	/**
	 * 상품특약매핑을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PdProdRiderVO
	 * @exception Exception
	 */
	public void updatePdProdRider(PdProdRiderVO vo) throws Exception {
		update("pdProdRiderDAO.updatePdProdRider", vo);
	}

	/**
	 * 상품특약매핑을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PdProdRiderVO
	 * @exception Exception
	 */
	public void deletePdProdRider(PdProdRiderVO vo) throws Exception {
		delete("pdProdRiderDAO.deletePdProdRider", vo);
	}

	/**
	 * 상품특약매핑을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdProdRiderVO
	 * @return 조회한 상품특약매핑
	 * @exception Exception
	 */
	public PdProdRiderVO selectPdProdRider(PdProdRiderVO vo) throws Exception {
		return (PdProdRiderVO) selectOne("pdProdRiderDAO.selectPdProdRider", vo);
	}

	/**
	 * 상품특약매핑 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품특약매핑 목록
	 * @exception Exception
	 */
	public List<?> selectPdProdRiderList(CmmDefaultVO searchVO) throws Exception {
		return selectList("pdProdRiderDAO.selectPdProdRiderList", searchVO);
	}

	/**
	 * 상품특약매핑 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품특약매핑 총 갯수
	 * @exception
	 */
	public int selectPdProdRiderListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("pdProdRiderDAO.selectPdProdRiderListTotCnt", searchVO);
	}

}
