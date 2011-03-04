package kr.co.nurilife.nbs.nb.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.nb.service.NbContractVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : NbContractDAO.java
 * @Description : 청약에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.17     이정민         최초생성
 * @ 2012.04.02     최동욱         CSR-2012-0244 성능 개선(인덱스 힌트 추가)
 * @ 2019.01.06     강민호         CSR-2019-0435 정렬순서 변경
 * @ 2024.08.28     정수진         CSR-2024-0388 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (이정민)
 * @since 2011.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("nbContractDAO")
public class NbContractDAO extends EgovAbstractMapper {

	/**
	 * 청약을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbContractVO
	 * @exception Exception
	 */
	public void insertNbContract(NbContractVO vo) throws Exception {
		insert("nbContractDAO.insertNbContract", vo);
	}

	/**
	 * 청약을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbContractVO
	 * @exception Exception
	 */
	public void updateNbContract(NbContractVO vo) throws Exception {
		update("nbContractDAO.updateNbContract", vo);
	}

	/**
	 * 청약을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbContractVO
	 * @exception Exception
	 */
	public void deleteNbContract(NbContractVO vo) throws Exception {
		delete("nbContractDAO.deleteNbContract", vo);
	}

	/**
	 * 청약을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbContractVO
	 * @return 조회한 청약
	 * @exception Exception
	 */
	public NbContractVO selectNbContract(NbContractVO vo) throws Exception {
		return (NbContractVO) selectOne("nbContractDAO.selectNbContract", vo);
	}

	/**
	 * 청약 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청약 목록
	 * @exception Exception
	 */
	public List<?> selectNbContractList(CmmDefaultVO searchVO) throws Exception {
		return selectList("nbContractDAO.selectNbContractList", searchVO);
	}

	/**
	 * 청약 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청약 총 갯수
	 * @exception
	 */
	public int selectNbContractListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("nbContractDAO.selectNbContractListTotCnt", searchVO);
	}

}
