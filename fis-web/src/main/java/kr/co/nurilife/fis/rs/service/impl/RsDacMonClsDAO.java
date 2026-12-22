package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import kr.co.nurilife.fis.rs.service.RsDacMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : RsDacMonClsDAO.java
 * @Description : 이연신계약비 월마감에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.11     강민호         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("rsDacMonClsDAO")
public class RsDacMonClsDAO extends EgovAbstractMapper {

	/**
	 * 이연신계약비 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsDacMonClsVO
	 * @exception Exception
	 */
	public void insertRsDacMonCls(RsDacMonClsVO vo) throws Exception {
		insert("rsDacMonClsDAO.insertRsDacMonCls", vo);
	}

	/**
	 * 이연신계약비 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsDacMonClsVO
	 * @exception Exception
	 */
	public void updateRsDacMonCls(RsDacMonClsVO vo) throws Exception {
		update("rsDacMonClsDAO.updateRsDacMonCls", vo);
	}

	/**
	 * 이연신계약비 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsDacMonClsVO
	 * @exception Exception
	 */
	public void deleteRsDacMonCls(RsDacMonClsVO vo) throws Exception {
		delete("rsDacMonClsDAO.deleteRsDacMonCls", vo);
	}

	/**
	 * 이연신계약비 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacMonClsVO
	 * @return 조회한 이연신계약비 월마감
	 * @exception Exception
	 */
	public RsDacMonClsVO selectRsDacMonCls(RsDacMonClsVO vo) throws Exception {
		return (RsDacMonClsVO) selectOne("rsDacMonClsDAO.selectRsDacMonCls", vo);
	}

	/**
	 * 이연신계약비 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 월마감 목록
	 * @exception Exception
	 */
	public List<?> selectRsDacMonClsList(CmmDefaultVO searchVO) throws Exception {
		return selectList("rsDacMonClsDAO.selectRsDacMonClsList", searchVO);
	}

	/**
	 * 이연신계약비 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 월마감 총 갯수
	 * @exception
	 */
	public int selectRsDacMonClsListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("rsDacMonClsDAO.selectRsDacMonClsListTotCnt", searchVO);
	}

}
