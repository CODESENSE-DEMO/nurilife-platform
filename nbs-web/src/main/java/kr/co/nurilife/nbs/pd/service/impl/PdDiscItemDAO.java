package kr.co.nurilife.nbs.pd.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pd.service.PdDiscItemVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : PdDiscItemDAO.java
 * @Description : 고지항목에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.17     한승우         최초생성
 * @ 2015.08.06     임재현         CSR-2015-0651 운영 오류 수정
 * @ 2016.06.19     최동욱         CSR-2016-0744 페이징 오류 수정
 * @ 2022.03.14     권혁진         CSR-2022-0797 조회조건 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2011.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("pdDiscItemDAO")
public class PdDiscItemDAO extends EgovAbstractMapper {

	/**
	 * 고지항목을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PdDiscItemVO
	 * @exception Exception
	 */
	public void insertPdDiscItem(PdDiscItemVO vo) throws Exception {
		insert("pdDiscItemDAO.insertPdDiscItem", vo);
	}

	/**
	 * 고지항목을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PdDiscItemVO
	 * @exception Exception
	 */
	public void updatePdDiscItem(PdDiscItemVO vo) throws Exception {
		update("pdDiscItemDAO.updatePdDiscItem", vo);
	}

	/**
	 * 고지항목을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PdDiscItemVO
	 * @exception Exception
	 */
	public void deletePdDiscItem(PdDiscItemVO vo) throws Exception {
		delete("pdDiscItemDAO.deletePdDiscItem", vo);
	}

	/**
	 * 고지항목을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdDiscItemVO
	 * @return 조회한 고지항목
	 * @exception Exception
	 */
	public PdDiscItemVO selectPdDiscItem(PdDiscItemVO vo) throws Exception {
		return (PdDiscItemVO) selectOne("pdDiscItemDAO.selectPdDiscItem", vo);
	}

	/**
	 * 고지항목 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고지항목 목록
	 * @exception Exception
	 */
	public List<?> selectPdDiscItemList(CmmDefaultVO searchVO) throws Exception {
		return selectList("pdDiscItemDAO.selectPdDiscItemList", searchVO);
	}

	/**
	 * 고지항목 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고지항목 총 갯수
	 * @exception
	 */
	public int selectPdDiscItemListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("pdDiscItemDAO.selectPdDiscItemListTotCnt", searchVO);
	}

}
