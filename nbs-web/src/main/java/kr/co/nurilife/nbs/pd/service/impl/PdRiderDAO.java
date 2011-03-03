package kr.co.nurilife.nbs.pd.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pd.service.PdRiderVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : PdRiderDAO.java
 * @Description : 특약에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.22     최동욱         최초생성
 * @ 2015.08.23     임재현         CSR-2015-0029 상품 개정 반영
 * @ 2017.10.13     최동욱         CSR-2017-0030 권한 체크 추가
 * @ 2019.03.13     정수진         CSR-2019-0095 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2011.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("pdRiderDAO")
public class PdRiderDAO extends EgovAbstractMapper {

	/**
	 * 특약을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PdRiderVO
	 * @exception Exception
	 */
	public void insertPdRider(PdRiderVO vo) throws Exception {
		insert("pdRiderDAO.insertPdRider", vo);
	}

	/**
	 * 특약을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PdRiderVO
	 * @exception Exception
	 */
	public void updatePdRider(PdRiderVO vo) throws Exception {
		update("pdRiderDAO.updatePdRider", vo);
	}

	/**
	 * 특약을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PdRiderVO
	 * @exception Exception
	 */
	public void deletePdRider(PdRiderVO vo) throws Exception {
		delete("pdRiderDAO.deletePdRider", vo);
	}

	/**
	 * 특약을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdRiderVO
	 * @return 조회한 특약
	 * @exception Exception
	 */
	public PdRiderVO selectPdRider(PdRiderVO vo) throws Exception {
		return (PdRiderVO) selectOne("pdRiderDAO.selectPdRider", vo);
	}

	/**
	 * 특약 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 특약 목록
	 * @exception Exception
	 */
	public List<?> selectPdRiderList(CmmDefaultVO searchVO) throws Exception {
		return selectList("pdRiderDAO.selectPdRiderList", searchVO);
	}

	/**
	 * 특약 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 특약 총 갯수
	 * @exception
	 */
	public int selectPdRiderListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("pdRiderDAO.selectPdRiderListTotCnt", searchVO);
	}

}
