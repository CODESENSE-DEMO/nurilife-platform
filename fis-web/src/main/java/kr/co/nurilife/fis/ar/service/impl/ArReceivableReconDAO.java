package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ar.service.ArReceivableReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ArReceivableReconDAO.java
 * @Description : 미수채권 대사에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     서준호         최초생성
 * @ 2017.07.07     강민호         CSR-2017-0559 개인정보 마스킹 적용
 * @ 2020.10.13     이정민         CSR-2020-0547 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("arReceivableReconDAO")
public class ArReceivableReconDAO extends EgovAbstractMapper {

	/**
	 * 미수채권 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArReceivableReconVO
	 * @exception Exception
	 */
	public void insertArReceivableRecon(ArReceivableReconVO vo) throws Exception {
		insert("arReceivableReconDAO.insertArReceivableRecon", vo);
	}

	/**
	 * 미수채권 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArReceivableReconVO
	 * @exception Exception
	 */
	public void updateArReceivableRecon(ArReceivableReconVO vo) throws Exception {
		update("arReceivableReconDAO.updateArReceivableRecon", vo);
	}

	/**
	 * 미수채권 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArReceivableReconVO
	 * @exception Exception
	 */
	public void deleteArReceivableRecon(ArReceivableReconVO vo) throws Exception {
		delete("arReceivableReconDAO.deleteArReceivableRecon", vo);
	}

	/**
	 * 미수채권 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableReconVO
	 * @return 조회한 미수채권 대사
	 * @exception Exception
	 */
	public ArReceivableReconVO selectArReceivableRecon(ArReceivableReconVO vo) throws Exception {
		return (ArReceivableReconVO) selectOne("arReceivableReconDAO.selectArReceivableRecon", vo);
	}

	/**
	 * 미수채권 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 대사 목록
	 * @exception Exception
	 */
	public List<?> selectArReceivableReconList(CmmDefaultVO searchVO) throws Exception {
		return selectList("arReceivableReconDAO.selectArReceivableReconList", searchVO);
	}

	/**
	 * 미수채권 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 대사 총 갯수
	 * @exception
	 */
	public int selectArReceivableReconListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("arReceivableReconDAO.selectArReceivableReconListTotCnt", searchVO);
	}

}
