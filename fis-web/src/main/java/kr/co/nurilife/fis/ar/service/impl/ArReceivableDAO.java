package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ar.service.ArReceivableVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ArReceivableDAO.java
 * @Description : 미수채권에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     권혁진         최초생성
 * @ 2015.06.15     황보람         CSR-2015-0011 화면 항목 변경
 * @ 2016.09.12     최동욱         CSR-2016-0376 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("arReceivableDAO")
public class ArReceivableDAO extends EgovAbstractMapper {

	/**
	 * 미수채권을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArReceivableVO
	 * @exception Exception
	 */
	public void insertArReceivable(ArReceivableVO vo) throws Exception {
		insert("arReceivableDAO.insertArReceivable", vo);
	}

	/**
	 * 미수채권을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArReceivableVO
	 * @exception Exception
	 */
	public void updateArReceivable(ArReceivableVO vo) throws Exception {
		update("arReceivableDAO.updateArReceivable", vo);
	}

	/**
	 * 미수채권을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArReceivableVO
	 * @exception Exception
	 */
	public void deleteArReceivable(ArReceivableVO vo) throws Exception {
		delete("arReceivableDAO.deleteArReceivable", vo);
	}

	/**
	 * 미수채권을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableVO
	 * @return 조회한 미수채권
	 * @exception Exception
	 */
	public ArReceivableVO selectArReceivable(ArReceivableVO vo) throws Exception {
		return (ArReceivableVO) selectOne("arReceivableDAO.selectArReceivable", vo);
	}

	/**
	 * 미수채권 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 목록
	 * @exception Exception
	 */
	public List<?> selectArReceivableList(CmmDefaultVO searchVO) throws Exception {
		return selectList("arReceivableDAO.selectArReceivableList", searchVO);
	}

	/**
	 * 미수채권 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 총 갯수
	 * @exception
	 */
	public int selectArReceivableListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("arReceivableDAO.selectArReceivableListTotCnt", searchVO);
	}

}
