package kr.co.nurilife.nbs.nb.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.nb.service.NbStatusHistVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : NbStatusHistDAO.java
 * @Description : 청약상태이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.20     윤태식         최초생성
 * @ 2012.11.16     윤태식         CSR-2012-0899 상품 개정 반영
 * @ 2014.07.14     서준호         CSR-2014-0867 컬럼 추가에 따른 수정
 * @ 2021.05.20     최동욱         CSR-2021-0461 신규 상품 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2011.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("nbStatusHistDAO")
public class NbStatusHistDAO extends EgovAbstractMapper {

	/**
	 * 청약상태이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbStatusHistVO
	 * @exception Exception
	 */
	public void insertNbStatusHist(NbStatusHistVO vo) throws Exception {
		insert("nbStatusHistDAO.insertNbStatusHist", vo);
	}

	/**
	 * 청약상태이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbStatusHistVO
	 * @exception Exception
	 */
	public void updateNbStatusHist(NbStatusHistVO vo) throws Exception {
		update("nbStatusHistDAO.updateNbStatusHist", vo);
	}

	/**
	 * 청약상태이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbStatusHistVO
	 * @exception Exception
	 */
	public void deleteNbStatusHist(NbStatusHistVO vo) throws Exception {
		delete("nbStatusHistDAO.deleteNbStatusHist", vo);
	}

	/**
	 * 청약상태이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbStatusHistVO
	 * @return 조회한 청약상태이력
	 * @exception Exception
	 */
	public NbStatusHistVO selectNbStatusHist(NbStatusHistVO vo) throws Exception {
		return (NbStatusHistVO) selectOne("nbStatusHistDAO.selectNbStatusHist", vo);
	}

	/**
	 * 청약상태이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청약상태이력 목록
	 * @exception Exception
	 */
	public List<?> selectNbStatusHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("nbStatusHistDAO.selectNbStatusHistList", searchVO);
	}

	/**
	 * 청약상태이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청약상태이력 총 갯수
	 * @exception
	 */
	public int selectNbStatusHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("nbStatusHistDAO.selectNbStatusHistListTotCnt", searchVO);
	}

}
