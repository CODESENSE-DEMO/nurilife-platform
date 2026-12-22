package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import kr.co.nurilife.fis.rs.service.RsDacHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : RsDacHistDAO.java
 * @Description : 이연신계약비 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     박지영         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("rsDacHistDAO")
public class RsDacHistDAO extends EgovAbstractMapper {

	/**
	 * 이연신계약비 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsDacHistVO
	 * @exception Exception
	 */
	public void insertRsDacHist(RsDacHistVO vo) throws Exception {
		insert("rsDacHistDAO.insertRsDacHist", vo);
	}

	/**
	 * 이연신계약비 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsDacHistVO
	 * @exception Exception
	 */
	public void updateRsDacHist(RsDacHistVO vo) throws Exception {
		update("rsDacHistDAO.updateRsDacHist", vo);
	}

	/**
	 * 이연신계약비 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsDacHistVO
	 * @exception Exception
	 */
	public void deleteRsDacHist(RsDacHistVO vo) throws Exception {
		delete("rsDacHistDAO.deleteRsDacHist", vo);
	}

	/**
	 * 이연신계약비 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacHistVO
	 * @return 조회한 이연신계약비 변경이력
	 * @exception Exception
	 */
	public RsDacHistVO selectRsDacHist(RsDacHistVO vo) throws Exception {
		return (RsDacHistVO) selectOne("rsDacHistDAO.selectRsDacHist", vo);
	}

	/**
	 * 이연신계약비 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectRsDacHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("rsDacHistDAO.selectRsDacHistList", searchVO);
	}

	/**
	 * 이연신계약비 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 변경이력 총 갯수
	 * @exception
	 */
	public int selectRsDacHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("rsDacHistDAO.selectRsDacHistListTotCnt", searchVO);
	}

}
