package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.sm.service.SmTemplateAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SmTemplateAtchDAO.java
 * @Description : 메시지템플릿 첨부에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.15     최동욱         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("smTemplateAtchDAO")
public class SmTemplateAtchDAO extends EgovAbstractMapper {

	/**
	 * 메시지템플릿 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmTemplateAtchVO
	 * @exception Exception
	 */
	public void insertSmTemplateAtch(SmTemplateAtchVO vo) throws Exception {
		insert("smTemplateAtchDAO.insertSmTemplateAtch", vo);
	}

	/**
	 * 메시지템플릿 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmTemplateAtchVO
	 * @exception Exception
	 */
	public void updateSmTemplateAtch(SmTemplateAtchVO vo) throws Exception {
		update("smTemplateAtchDAO.updateSmTemplateAtch", vo);
	}

	/**
	 * 메시지템플릿 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmTemplateAtchVO
	 * @exception Exception
	 */
	public void deleteSmTemplateAtch(SmTemplateAtchVO vo) throws Exception {
		delete("smTemplateAtchDAO.deleteSmTemplateAtch", vo);
	}

	/**
	 * 메시지템플릿 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateAtchVO
	 * @return 조회한 메시지템플릿 첨부
	 * @exception Exception
	 */
	public SmTemplateAtchVO selectSmTemplateAtch(SmTemplateAtchVO vo) throws Exception {
		return (SmTemplateAtchVO) selectOne("smTemplateAtchDAO.selectSmTemplateAtch", vo);
	}

	/**
	 * 메시지템플릿 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 첨부 목록
	 * @exception Exception
	 */
	public List<?> selectSmTemplateAtchList(CmmDefaultVO searchVO) throws Exception {
		return selectList("smTemplateAtchDAO.selectSmTemplateAtchList", searchVO);
	}

	/**
	 * 메시지템플릿 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 첨부 총 갯수
	 * @exception
	 */
	public int selectSmTemplateAtchListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("smTemplateAtchDAO.selectSmTemplateAtchListTotCnt", searchVO);
	}

}
