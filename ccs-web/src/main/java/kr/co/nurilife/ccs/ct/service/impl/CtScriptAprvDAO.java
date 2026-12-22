package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtScriptAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtScriptAprvDAO.java
 * @Description : 상담스크립트 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.08     정수진         최초생성
 * @ 2016.08.01     임재현         CSR-2016-0195 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctScriptAprvDAO")
public class CtScriptAprvDAO extends EgovAbstractMapper {

	/**
	 * 상담스크립트 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtScriptAprvVO
	 * @exception Exception
	 */
	public void insertCtScriptAprv(CtScriptAprvVO vo) throws Exception {
		insert("ctScriptAprvDAO.insertCtScriptAprv", vo);
	}

	/**
	 * 상담스크립트 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtScriptAprvVO
	 * @exception Exception
	 */
	public void updateCtScriptAprv(CtScriptAprvVO vo) throws Exception {
		update("ctScriptAprvDAO.updateCtScriptAprv", vo);
	}

	/**
	 * 상담스크립트 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtScriptAprvVO
	 * @exception Exception
	 */
	public void deleteCtScriptAprv(CtScriptAprvVO vo) throws Exception {
		delete("ctScriptAprvDAO.deleteCtScriptAprv", vo);
	}

	/**
	 * 상담스크립트 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtScriptAprvVO
	 * @return 조회한 상담스크립트 결재
	 * @exception Exception
	 */
	public CtScriptAprvVO selectCtScriptAprv(CtScriptAprvVO vo) throws Exception {
		return (CtScriptAprvVO) selectOne("ctScriptAprvDAO.selectCtScriptAprv", vo);
	}

	/**
	 * 상담스크립트 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 결재 목록
	 * @exception Exception
	 */
	public List<?> selectCtScriptAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctScriptAprvDAO.selectCtScriptAprvList", searchVO);
	}

	/**
	 * 상담스크립트 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 결재 총 갯수
	 * @exception
	 */
	public int selectCtScriptAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctScriptAprvDAO.selectCtScriptAprvListTotCnt", searchVO);
	}

}
