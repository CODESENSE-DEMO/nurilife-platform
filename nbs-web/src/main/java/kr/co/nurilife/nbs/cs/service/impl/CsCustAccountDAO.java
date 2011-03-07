package kr.co.nurilife.nbs.cs.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.cs.service.CsCustAccountVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CsCustAccountDAO.java
 * @Description : 고객계좌에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.12     권혁진         최초생성
 * @ 2016.11.17     황보람         CSR-2016-0484 성능 개선(인덱스 힌트 추가)
 * @ 2024.09.24     황보람         CSR-2024-0346 신규 상품 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2011.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("csCustAccountDAO")
public class CsCustAccountDAO extends EgovAbstractMapper {

	/**
	 * 고객계좌을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CsCustAccountVO
	 * @exception Exception
	 */
	public void insertCsCustAccount(CsCustAccountVO vo) throws Exception {
		insert("csCustAccountDAO.insertCsCustAccount", vo);
	}

	/**
	 * 고객계좌을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CsCustAccountVO
	 * @exception Exception
	 */
	public void updateCsCustAccount(CsCustAccountVO vo) throws Exception {
		update("csCustAccountDAO.updateCsCustAccount", vo);
	}

	/**
	 * 고객계좌을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CsCustAccountVO
	 * @exception Exception
	 */
	public void deleteCsCustAccount(CsCustAccountVO vo) throws Exception {
		delete("csCustAccountDAO.deleteCsCustAccount", vo);
	}

	/**
	 * 고객계좌을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustAccountVO
	 * @return 조회한 고객계좌
	 * @exception Exception
	 */
	public CsCustAccountVO selectCsCustAccount(CsCustAccountVO vo) throws Exception {
		return (CsCustAccountVO) selectOne("csCustAccountDAO.selectCsCustAccount", vo);
	}

	/**
	 * 고객계좌 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객계좌 목록
	 * @exception Exception
	 */
	public List<?> selectCsCustAccountList(CmmDefaultVO searchVO) throws Exception {
		return selectList("csCustAccountDAO.selectCsCustAccountList", searchVO);
	}

	/**
	 * 고객계좌 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객계좌 총 갯수
	 * @exception
	 */
	public int selectCsCustAccountListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("csCustAccountDAO.selectCsCustAccountListTotCnt", searchVO);
	}

}
